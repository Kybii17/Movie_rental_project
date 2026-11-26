package fr.univangers.kml;

import fr.univangers.kml.dto.CharacterDto;
import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.dto.VirtualServiceMovieDto;
import fr.univangers.kml.thrift.generated.MovieDto;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to merge Thrift MovieDto and TMDb MovieInfoDto into a unified VirtualServiceMovieDto.
 */
public class ServicesDtoToVirtualServiceMovieDTO {

	/**
	 * Combines personal movie data from Thrift with public metadata from TMDb.
	 *
	 * @param movie The Thrift MovieDto containing user viewing info
	 * @param movieInfo The TMDb MovieInfoDto containing public metadata (can be null)
	 * @return A unified VirtualServiceMovieDto object
	 */
	public static VirtualServiceMovieDto ToVirtualServiceMovieDto(MovieDto movie, MovieInfoDto movieInfo) {
		// Fallback to empty collections/null if TMDb data is unavailable
		List<String> genres = (movieInfo != null) ? movieInfo.getGenre() : new ArrayList<>();
		URL posterPath = (movieInfo != null) ? movieInfo.getPosterPath() : null;
		List<CharacterDto> characters = (movieInfo != null) ? movieInfo.getCharacters() : new ArrayList<>();

		// Normalize points from integer representation back to decimal scale (0-10)
		Double finalPoints = (movie.getVisualisationDate() == null || movie.getVisualisationDate().isEmpty())
				? null
				: movie.getPoints() / 10.0;

		return new VirtualServiceMovieDto(
				movie.getTitle(),
				movie.getYear(),
				movie.getVisualisationDate(),
				finalPoints,
				genres,
				posterPath,
				characters
		);
	}
}