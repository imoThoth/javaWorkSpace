package org.example;

import com.gargoylesoftware.htmlunit.WebClient;
import com.gargoylesoftware.htmlunit.html.HtmlAnchor;
import com.gargoylesoftware.htmlunit.html.HtmlElement;
import com.gargoylesoftware.htmlunit.html.HtmlPage;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {



        try (WebClient webClient = new WebClient()) {
            // Configure the web client
            webClient.getOptions().setThrowExceptionOnScriptError(false);
            webClient.getOptions().setCssEnabled(false);
            webClient.getOptions().setJavaScriptEnabled(true);

            // Load the search results page (example: Total Jobs)
            String jobSearchUrl = "https://www.totaljobs.com/jobs/software-developer";
            HtmlPage page = webClient.getPage(jobSearchUrl);

            // Extract job postings (XPath for job listings varies per site)
            List<HtmlElement> jobElements = page.getByXPath("//div[@class='job-title']/a");
            for (HtmlElement jobElement : jobElements) {
                // Extract job details
                HtmlAnchor jobAnchor = (HtmlAnchor) jobElement;
                String jobTitle = jobAnchor.asNormalizedText();
                String jobLink = jobAnchor.getHrefAttribute();

                // Print job information
                System.out.println("Job Title: " + jobTitle);
                System.out.println("Job Link: " + jobLink);
                System.out.println("----");
            }

            // Handle pagination (Example for Total Jobs)
            HtmlAnchor nextPage = page.getFirstByXPath("//a[@class='next']");
            if (nextPage != null) {
                HtmlPage nextPageContent = nextPage.click();
                System.out.println("Next Page URL: " + nextPageContent.getUrl());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}