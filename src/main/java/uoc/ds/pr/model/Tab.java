package uoc.ds.pr.model;

import uoc.ds.pr.pr2.NavigationHistory;

public class Tab {

    //Atributs
    private String id;
    private NavigationHistory navigationHistory;

    //Constructor
    public Tab(String id) {
        this.id = id;
        this.navigationHistory = new NavigationHistory();
    }

    //Getters
    public String getId(){
        return id;
    }

    public NavigationHistory getNavigationHistory(){
        return navigationHistory;
    }

    //Retorna la pàgina actual de la navegació
    public WebPage getCurrentPage(){
        return navigationHistory.getCurrentPage();
    }
}
