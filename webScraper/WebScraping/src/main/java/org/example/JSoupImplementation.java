package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;

public class JSoupImplementation {

    public static void main(String[] args) {

        Document document = null;

        try{
            Document doc = Jsoup.connect("https://www.totaljobs.com/jobs/java-developer/")
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")
                    .timeout(10000)  // 10 seconds timeout
                    .get();

            Elements jobCards = doc.select(".job");

            for (Element jobCard : jobCards) {
                String title = jobCard.select(".job-title").text();
                String company = jobCard.select(".company").text();
                String location = jobCard.select(".location").text();
                String salary = jobCard.select(".salary").text();
                String description = jobCard.select(".description").text();

                System.out.println("Title: " + title);
                System.out.println("Company: " + company);
                System.out.println("Location: " + location);
                System.out.println("Salary: " + salary);
                System.out.println("Description: " + description);
                System.out.println("---------------------------");
            }

        }catch (IOException e){
            throw new RuntimeException(e);
        }

        Elements links = document.select("a[href]");

        for (Element link : links) {
            System.out.println("Title: " + link.text());
            System.out.println("Link: " + link.attr("href"));
        }
    }
}
