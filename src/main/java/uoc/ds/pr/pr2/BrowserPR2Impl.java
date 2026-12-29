package uoc.ds.pr.pr2;
import edu.uoc.ds.traversal.Iterator;
import uoc.ds.pr.exceptions.*;
import uoc.ds.pr.model.*;
import uoc.ds.pr.repository.linear.*;
import uoc.ds.pr.util.DNSResolver;
import uoc.ds.pr.util.OrderedVector;

import java.time.LocalDateTime;

public class BrowserPR2Impl implements Browser {

    protected UserProfileRepository userAccountRepository;
    protected ExtensionRepository extensionRepository;
    protected WebPageRepository webPageRepository;

    //10 Pàgines més visitades
    protected static final int MAX_TOP_10_VISITED_WEBS = 10;
    protected OrderedVector<WebPage> top10MostVisitedWebs;
    protected int numTopVisitedWebs;

    protected DNSResolver dnsResolver;

    public BrowserPR2Impl() {
        this.userAccountRepository = new UserProfileRepository();
        this.extensionRepository = new ExtensionRepository();

        this.top10MostVisitedWebs = new OrderedVector<>(
                MAX_TOP_10_VISITED_WEBS,
                (webPage1, webPage2) -> {
                    //Comparem per nombre de visites
                    int result = Integer.compare(
                            webPage2.getVisits(),
                            webPage1.getVisits()
                    );
                    //Si són iguals, comparem per url
                    if (result == 0) {
                        result = webPage1.getUrl().compareTo(webPage2.getUrl());
                    }

                    return result;
                }
        );

        this.webPageRepository = new WebPageRepository();
        this.dnsResolver = new DNSResolver();
    }

    @Override
    public void addUserProfile(String userId, String name, String user, String pass) {
        userAccountRepository.addOrUpdateUserAccount(userId, name, user, pass);
    }

    @Override
    public void addBookmark(String userId, String title, String url, String path) throws UserProfileNotFoundException, FolderNotFoundException {
        UserProfile userAccount = userAccountRepository.getUserOrThrow(userId);
        userAccount.addBookmark(title, url, path);
    }

    @Override
    public void editConfigurationOption(String coId, String userId, String property, String value) throws UserProfileNotFoundException {
        UserProfile userAccount = userAccountRepository.getUserOrThrow(userId);
        userAccount.setConfigurationOption(coId, property, value);
    }

    //Instal·lar una extensió a un compte d'usuari
    @Override
    public void installExtension(String userId, String extensionId)   throws UserProfileNotFoundException, ExtensionNotFoundException, ExtensionAlreadyInstalledException {
        UserProfile userAccount = userAccountRepository.getUserOrThrow(userId);
        Extension extension = extensionRepository.getExtensionOrThrow(extensionId);

        if (userAccount.hasExtension(extensionId)) {
            throw new ExtensionAlreadyInstalledException();
        }

        userAccount.addExtension(extension);
    }

    //Registra una valoració de l'extensió
    @Override
    public void rateExtension(String userId, String extensionId, Browser.Score score, String comment, LocalDateTime date) throws ExtensionNotFoundException, UserProfileNotFoundException, DuplicateRatingException {
       Extension extension = extensionRepository.getExtensionOrThrow(extensionId);
       UserProfile userAccount = userAccountRepository.getUserOrThrow(userId);

       if(!userAccount.hasExtension(extensionId)){
           throw new ExtensionNotFoundException();
       }

       extension.addRating(score, comment, date, userAccount);
    }


    @Override
    public void visitWeb(String userId, String tabId, String url, LocalDateTime dateTime) throws UserProfileNotFoundException, WebPageNotFoundException, TabNotFoundException {
        //Usuari existeix
        UserProfile user = userAccountRepository.getUserOrThrow(userId);

        //Pestanya existeix
        Tab tab = user.getTab(tabId);

        if(tab == null){
            throw new TabNotFoundException();
        }
        //Pàgina existeix
        WebPage webPage = webPageRepository.getWebPage(url);
        if (webPage == null) {
            throw new WebPageNotFoundException();
        }

        //Registrem la visita a l'historial
        user.addVisitToHistory(url, dateTime, webPage);

        // Registrem la visita a l'historial de navegació de la pestanya.
        tab.getNavigationHistory().visit(webPage);

        // Actualitzem les 10 pàgines més visitades.
        top10MostVisitedWebs.update(webPage);
    }

    //Navegació cap endarrere
    @Override
    public WebPage backWeb(String userId, String tabId) throws UserProfileNotFoundException, TabNotFoundException {
        //Usuari existeix
        UserProfile userAccount = userAccountRepository.getUserOrThrow(userId);

        //Pestanya existeix
        Tab tab = userAccount.getTab(tabId);

        if(tab == null){
            throw new TabNotFoundException();
        }

        return tab.getNavigationHistory().back();
    }

    //Navegació cap endavant
    @Override
    public WebPage forwardWeb(String userID, String tabId) throws UserProfileNotFoundException, TabNotFoundException {
        //Usuari existeix
        UserProfile userAccount = userAccountRepository.getUserOrThrow(userID);

        //Pestanya existeix
        Tab tab = userAccount.getTab(tabId);

        if(tab == null){
            throw new TabNotFoundException();
        }


        return tab.getNavigationHistory().forward();
    }

    //Retorna les 10 pàgines més visitades
    @Override
    public Iterator<WebPage> getTop10MostVisitedWebs()
            throws NoWebPagesFoundException {

        if (top10MostVisitedWebs.isEmpty()) {
            throw new NoWebPagesFoundException();
        }

        return top10MostVisitedWebs.values();
    }

    @Override
    public WebPage getMostVisitedWebByUser(String userId) throws UserProfileNotFoundException, NoWebPagesFoundException {
        UserProfile user = userAccountRepository.getUserOrThrow(userId);
        WebPage webPage = user.getMostVisitedWeb();
        if (webPage == null) {
            throw new NoWebPagesFoundException();
        }
        return webPage;
    }

    @Override

    public Iterator<HistoryWebPage> getHistoryWebsByUser(String userId) throws UserProfileNotFoundException, NoHistoryFoundException {
        UserProfile user = userAccountRepository.getUserOrThrow(userId);
        Iterator<HistoryWebPage> it = user.getHistoryIterator();
        if (it == null || !it.hasNext()) {
            throw new NoHistoryFoundException();
        }
        return it;
    }

    @Override
    public Iterator<Bookmark> getAllBookmarksByUser(String userId) throws UserProfileNotFoundException, NoBookmarksFoundException {
        UserProfile user = userAccountRepository.getUserOrThrow(userId);
        Iterator<Bookmark> it = user.getBookmarks();
        if (it == null || !it.hasNext()) {
            throw new NoBookmarksFoundException();
        }
        return it;
    }

    @Override
    public int getTotalUsersAccounts() {
        return userAccountRepository.numUserAccounts();
    }

    @Override
    public BrowserHelper getHelper(){
        return new BrowserHelperImpl(this);
    }

}