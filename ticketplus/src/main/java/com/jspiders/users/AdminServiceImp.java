package com.jspiders.users;

import com.jspiders.dao.MovieDaoImp;
import com.jspiders.dto.MovieDto;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import com.jspiders.service.MovieServiceImp;

import java.util.Scanner;

public class AdminServiceImp implements AdminService{
    @Override
    public void createMovie() {
        System.out.println("Testing ADD Movie");
        try {

            MovieServiceImp movieService = new MovieServiceImp();

            Scanner sc = new Scanner(System.in);

            MovieDto movieDto = new MovieDto();

            System.out.println("Enter Movie title : ");
            String title = sc.next();

            movieDto.setTitle(title);

            System.out.println("Enter Movie certification type : ");
            String certification = sc.next();
            movieDto.setCertification(certification);

            System.out.println("Enter Movie language : ");
            String language = sc.next();
            movieDto.setLanguage(language);

            System.out.println("Enter Movie duration : ");
            int duration = sc.nextInt();
            movieDto.setDuration(120);



            movieDto.setStatus(MovieStatus.AVAILABLE);
            movieDto.setCreated(301l);

            System.out.println();
            System.out.println("=======Verify move Details =======");
            System.out.println(movieDto);
            System.out.println("=======Verify move Details =======");
            System.out.println();

            movieService.addMovie(movieDto);

            System.out.println("✅ADD MOVIE Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD MOVIE Test FAILED");
            ex.printStackTrace();
        }
    }
}
