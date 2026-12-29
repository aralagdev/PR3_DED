package uoc.ds.pr.model;

import uoc.ds.pr.pr2.Browser;


import java.time.LocalDateTime;

public class Rating {

    //Atributs
    private Browser.Score score;
    private String comment;
    private LocalDateTime date;
    private UserProfile userProfile;

    //Constructor
    public Rating(Browser.Score score, String comment, LocalDateTime date, UserProfile userProfile){
        this.score = score;
        this.comment = comment;
        this.date = date;
        this.userProfile = userProfile;

    }

    //Getters
    public Browser.Score getScore(){
        return score;
    }

    public String getComment(){
        return comment;
    }

    public LocalDateTime getDate(){
        return date;
    }

    public UserProfile getUserProfile(){
        return userProfile;
    }

}
