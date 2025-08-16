package testjava;

import java.util.HashMap;
import java.util.Random;

public class URLShortnr {

    private final HashMap<String, String> keyMap;
    private final HashMap<String, String> valueMap;

    private String domain;
    private final char[] myChars;
    private final Random myRand;
    private int keyLength;
    private String url;

    // Default Constructor
    URLShortnr() {
        keyMap = new HashMap<>();
        valueMap = new HashMap<>();
        myRand = new Random();
        keyLength = 8;
        myChars = new char[62];
        for (int i = 0; i < 62; i++) {
            int j;
            if (i < 10) {
                j = i + 48;
            } else if (i <= 35) {
                j = i + 55;
            } else {
                j = i + 61;
            }
            myChars[i] = (char) j;
        }
        domain = "http://fkt.in";
    }

    // Constructor which enables you to define tiny URL key length and base URL
    // name
    URLShortnr(int length, String newDomain) {
        this();
        this.keyLength = length;
        if (!newDomain.isEmpty()) {
            newDomain = sanitizeURL(newDomain);
            domain = newDomain;
        }
    }

    // shortenURL- the public method which can be called to shorten a given URL
    public String shortenURL(String longURL) {
        String shortURL = "";
        if (validateURL(longURL)) {
            longURL = sanitizeURL(longURL);
            if (valueMap.containsKey(longURL)) {
                shortURL = domain + "/" + valueMap.get(longURL);
            } else {
                shortURL = domain + "/" + getKey(longURL);
            }
        }
        // add http part
        return shortURL;
    }

    // expandURL- public method which returns back the original URL given the shortened url
    public String expandURL(String shortURL) {
        String longURL;
        String key = shortURL.substring(domain.length() + 1);
        longURL = keyMap.get(key);
        return longURL;
    }

    // Validate URL
    boolean validateURL(String url) {
        this.url = url;
        return true;
    }

    // sanitizeURL-This method should take care various issues with a valid url

    String sanitizeURL(String url) {
        if (url.startsWith("http://"))
            url = url.substring(7);

        if (url.startsWith("https://"))
            url = url.substring(8);

        if (url.charAt(url.length() - 1) == '/')
            url = url.substring(0, url.length() - 1);
        return url;
    }


     //Get Key method

    private String getKey(String longURL) {
        String key;
        key = generateKey();
        keyMap.put(key, longURL);
        valueMap.put(longURL, key);
        return key;
    }

    // generateKey
    private String generateKey() {
        StringBuilder key = new StringBuilder();
        boolean flag = true;
        while (flag) {
            key = new StringBuilder();
            for (int i = 0; i <= keyLength; i++) {
                key.append(myChars[myRand.nextInt(62)]);
            }
            // System.out.println("Iteration: "+ counter + "Key: "+ key);
            if (!keyMap.containsKey(key.toString())) {
                flag = false;
            }
        }
        return key.toString();
    }

    // testing the code
    public static void main(String[] args) {
        testjava.URLShortnr u = new testjava.URLShortnr(5, "www.tinyurl.com/");
        String[] urls = { "www.google.com/", "www.google.com",
                "http://www.yahoo.com", "www.yahoo.com/", "www.amazon.com",
                "www.amazon.com/page1.php", "www.amazon.com/page2.php",
                "www.flipkart.in", "www.rediff.com", "www.techmeme.com",
                "www.techcrunch.com", "www.lifehacker.com", "www.icicibank.com" };

        for (String s : urls) {
            System.out.println("URL:" + s + "\tTiny: "
                    + u.shortenURL(s) + "\tExpanded: "
                    + u.expandURL(u.shortenURL(s)));
        }
    }

    public String getUrl() {
        return url;
    }

}
