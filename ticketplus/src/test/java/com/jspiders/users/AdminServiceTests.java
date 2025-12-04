package com.jspiders.users;

public class AdminServiceTests {

    public static void main(String[] args) {
        createMovieTest();
    }
    private static void createMovieTest() {
        try{
            AdminServiceImp adminService = new AdminServiceImp();
            adminService.createMovie();
            System.out.println("admim- create movie test passed");
        }
        catch(Exception e){
            System.out.println("admim- create movie test failed");
            e.printStackTrace();
        }

    }

}
