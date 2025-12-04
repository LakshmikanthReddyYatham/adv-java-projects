package com.jspiders.dao;

import com.jspiders.entity.MovieEntity;

import com.jspiders.enums.MovieStatus;

import java.util.List;

public class MovieDaoTests {

    private static Object CertificateType;

    public static void main(String[] args) {

        // testAddMovie();
        // testGetMovieByStatus();
        testGetMovieByTitle();
    }

    public static void testAddMovie()
    {
        System.out.println("Testing ADD Movie");
        try {

            MovieDaoImp movieDao = new MovieDaoImp();

            MovieEntity movieEntity = new MovieEntity();
            movieEntity.setTitle("Movie-1");
            movieEntity.setCertification(CertificateType.toString());
            movieEntity.setLanguage("ENG");
            movieEntity.setDuration(120);
            movieEntity.setStatus(MovieStatus.AVAILABLE);

            movieDao.addMovie(movieEntity);

            System.out.println("✅ADD MOVIE Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD MOVIE Test FAILED");
            ex.printStackTrace();
        }
    }

    public static void testGetMovieByStatus()
    {
        System.out.println("Testing Get Movie By Status");
        try {

            MovieDaoImp movieDao = new MovieDaoImp();
            List<MovieEntity> movieByStatusList = movieDao.getMovieByStatus(MovieStatus.AVAILABLE);

            for (MovieEntity mov: movieByStatusList)
            {
                System.out.println(mov);
            }
            System.out.println("✅Get Movie By Status Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌Get Movie By Status Test FAILED");
            ex.printStackTrace();
        }
    }

    public static void testGetMovieByTitle()
    {
        System.out.println("Testing Get Movie By Title");
        try {

            MovieDaoImp movieDao = new MovieDaoImp();
            MovieEntity movieEntity = movieDao.getMovieByTitle("aaa");
            System.out.println(movieEntity);

            System.out.println("✅Get Get Movie By Title Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌Get Get Movie By Title Test FAILED");
            ex.printStackTrace();
        }
    }


}