package fr.univangers.kml;

import fr.univangers.kml.thrift.generated.MovieDto;

import fr.univangers.kml.dto.AddMovieInputDto;
import fr.univangers.kml.dto.CharacterDto;
import fr.univangers.kml.dto.MovieInfoDto;
import fr.univangers.kml.dto.VirtualServiceMovieDto;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ServicesDtoToVirtualServiceMovieDTO {

	//  MovieDto, MovieInfoDto -> VirtualServiceMovieDto
	public static VirtualServiceMovieDto ToVirtualServiceMovieDto(MovieDto movie, MovieInfoDto movieInfo) {

		List<String> genres = (movieInfo != null) ? movieInfo.getGenre() : new ArrayList<>();
		URL posterPath = (movieInfo != null) ? movieInfo.getPosterPath() : null;
		List<CharacterDto> characters = (movieInfo != null) ? movieInfo.getCharacters() : new ArrayList<>();

		Double finalPoints = (movie.getVisualisationDate() == null) ? null : movie.getPoints() / 10.0;

		return new VirtualServiceMovieDto(movie.getTitle(), movie.getYear(), movie.getVisualisationDate(), finalPoints,
				genres, posterPath, characters);
	}


	//  AddMovieInputDto -> MovieDto
	public static MovieDto toMovieDto(AddMovieInputDto input) {
		if (input.getVisualisationDate() == null || input.getVisualisationDate().isEmpty()) {
			return new MovieDto(input.getTitle(), input.getYear(), "", (short) 0);
		}
		return new MovieDto(input.getTitle(), input.getYear(), input.getVisualisationDate(), (short) (input.getPoints()*10)
        );
	}
}