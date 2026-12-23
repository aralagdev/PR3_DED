package uoc.ds.pr.model;


import uoc.ds.pr.pr3.Browser.Urgency;

import java.time.LocalDateTime;

public class Download {

    //Atributs
    private String downloadId;
    private String url;
    private String fileName;
    private int size;
    private Urgency urgency;
    private LocalDateTime dateTime;

    //Constructor
    public Download(String downloadId, String url, String fileName, int size, Urgency urgency, LocalDateTime dateTime) {
        this.downloadId = downloadId;
        this.url = url;
        this.fileName = fileName;
        this.size = size;
        this.urgency = urgency;
        this.dateTime = dateTime;
    }

    //Getters
    public String getDownloadId(){
        return downloadId;
    }

    public String getUrl(){
        return url;
    }

    public String getFileName(){
        return fileName;
    }

    public int getSize(){
        return size;
    }

    public Urgency getUrgency(){
        return urgency;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}
