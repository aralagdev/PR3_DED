package uoc.ds.pr.model;

import edu.uoc.ds.adt.sequential.LinkedList;
import edu.uoc.ds.adt.sequential.List;
import edu.uoc.ds.traversal.Iterator;
import uoc.ds.pr.exceptions.DuplicateRatingException;
import uoc.ds.pr.pr2.Browser;

import java.time.LocalDateTime;

public class Extension {
    private String extensionId;
    private String name;
    private String packagePath;
    private String version;
    private List<Rating> ratings;

    public Extension(String extensionId, String name, String packagePath, String version) {
        this.extensionId = extensionId;
        this.name = name;
        this.packagePath = packagePath;
        this.version = version;
        this.ratings = new LinkedList<>();
    }


    public void update(String name, String packagePath, String version) {
        this.name = name;
        this.packagePath = packagePath;
        this.version = version;
    }

    //Afegeix una valoració
    public void addRating(Browser.Score score, String comment, LocalDateTime date, UserProfile userProfile) throws DuplicateRatingException {
        Iterator<Rating> iterator = ratings.values();

        while (iterator.hasNext()) {
            Rating rating = iterator.next();

            if (rating.getUserProfile().getUserId()
                    .equals(userProfile.getUserId())) {
                throw new DuplicateRatingException();
            }
        }

        ratings.insertEnd(new Rating(score, comment, date, userProfile));
    }

    public Iterator<Rating> getRatingsIterator() {
        return this.ratings.values();
    }

    public int numRatings(){
        return ratings.size();
    }

    public String getExtensionId() {
        return extensionId;
    }

    public void setExtensionId(String extensionId) {
        this.extensionId = extensionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPackagePath() {
        return packagePath;
    }

    public void setPackagePath(String packagePath) {
        this.packagePath = packagePath;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}