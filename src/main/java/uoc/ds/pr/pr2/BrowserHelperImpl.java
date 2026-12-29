package uoc.ds.pr.pr2;

import uoc.ds.pr.model.*;


public class BrowserHelperImpl implements BrowserHelper {
    private BrowserPR2Impl browser;

    public BrowserHelperImpl(BrowserPR2Impl browser) {
        this.browser = browser;
    }


    @Override
    public UserProfile getUserProfile(String id) {
        return browser.userAccountRepository.getUserAccount(id);
    }

    @Override
    public int numUserProfiles() {
        return browser.userAccountRepository.numUserAccounts();
    }

    @Override
    public int numBookmarksByUser(String id) {
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(id);
        return (userAccount!=null?userAccount.numBookmarks():null);
    }


    @Override
    public Bookmark getBookmark(String userId, String url) {
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(userId);

        return (userAccount!=null?userAccount.getBookmark(url):null);
    }


    @Override
    public ConfigurationOption getConfigurationOption(String userId, String co) {
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(userId);

        return (userAccount!=null?userAccount.getConfigurationOption(co):null);
    }

    @Override
    public int numConfigurationOptionsByUser(String userId) {
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(userId);
        return (userAccount!=null?userAccount.numConfigurationOptions():null);

    }

    @Override
    public int numExtensions() {
        return browser.extensionRepository.numExtensions();
    }

    @Override
    public int numExtensionsByUser(String userId) {
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(userId);
        return (userAccount!=null?userAccount.numExtensions():null);
    }

    @Override
    public Extension getExtension(String extensionId) {
        Extension extension = browser.extensionRepository.getExtension(extensionId);
        return extension;
    }

    //Nombre de valoracions de l'extensió
    @Override
    public int numRatingsByExtension(String extensionId) {
        Extension extension = browser.extensionRepository.getExtension(extensionId);
        return (extension!=null?extension.numRatings():0);
    }

    @Override
    public int numHistoryByUser(String userId) {
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(userId);
        return (userAccount!=null?userAccount.numHistory():0);
    }

    @Override
    public String getLastVisitedWeb(String userId) {
        WebPage webPage = null;
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(userId);
        if (userAccount!=null) {
            webPage = userAccount.lastVisitWeb();
        }
        return (webPage!=null?webPage.getUrl():null);
    }

    //Retorna la pàgina actual d'una pestanya d'un usuari concret
    @Override
    public WebPage getCurrentWebPage(String userId, String tabId) {
        UserProfile userAccount = browser.userAccountRepository.getUserAccount(userId);

        if(userAccount == null){
            return null;
        }

        //Pestanya de l'usuari
        Tab tab = userAccount.getTab(tabId);

        //Retorna la pestanya o null si no existeix
        return (tab != null ? tab.getCurrentPage() : null);
    }

    //Retorna una pàgina web del repositori
    @Override
    public WebPage getWebPage(String url){
        return browser.webPageRepository.getWebPage(url);
    }

    //Retorna el nombre de pàgines del repositori
    @Override
    public int numWebPages() {
        return browser.webPageRepository.numWebPages();
    }


    @Override
    public  void addDNSEntry(String host, String ip) {
        browser.dnsResolver.add(new DNSEntry(host, ip));
    }

    @Override
    public int numDNSEntries() {
       return  browser.dnsResolver.size();
    }

}
