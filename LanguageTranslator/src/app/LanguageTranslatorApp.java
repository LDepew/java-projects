package app;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

//import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

//import Selenium
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class LanguageTranslatorApp {

	JFrame frame;
	JPanel main;
	JLabel inputNameText;
	JPanel inputNamePanel;
	JPanel inputPanel;
	JTextField inputText;
	JPanel translateButtonPanel;
	JButton translateButton;
	JPanel outputPanel;
	JLabel outputText;
	
	public static String translateText = "";
	public static String translatedText = "Bob";
	public static final String GOOGLE_SEARCH_URL = "https://www.google.com/search";
	
	public LanguageTranslatorApp() {
		
		frame = new JFrame();
		frame.setSize(800, 650);
		frame.setResizable(true);
		
		main = new JPanel();
		main.setSize(800, 650);
		
		inputNameText = new JLabel("Please input the sentence(s) you would like translated");
		inputNameText.setFont(new Font("Verdana", 1, 20));
		
		inputNamePanel = new JPanel();
		inputNamePanel.setPreferredSize(new Dimension(750, 50));
		inputNamePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, false));
		inputNamePanel.add(inputNameText);
		
		inputText = new JTextField();
		inputText.setPreferredSize(new Dimension(740, 190));
		inputText.setFont(new Font("Verdana", 1, 20));
		inputText.setHorizontalAlignment(JTextField.CENTER);
		
		inputPanel = new JPanel();
		inputPanel.setPreferredSize(new Dimension(750, 200));
		inputPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, false));
		inputPanel.add(inputText);
		
		translateButton = new JButton("Translate");
		translateButton.setFont(new Font("Verdana", 1, 20));
		translateButton.setPreferredSize(new Dimension(400, 65));
		translateButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				translateText = inputText.getText();
				translatedText = translateText;
				 outputText.setText(translatedText);
				 
				 try {
			         String search = "?q="+translateText.toString().trim() + " in spanish";
			         search = search.replaceAll(" ","+");
			         String url = GOOGLE_SEARCH_URL + search;
			         java.awt.Desktop.getDesktop().browse(java.net.URI.create(url));
			         System.out.println(url);
			         testJsoup();
			         //final Document document = Jsoup.connect(url).get();
			         final Document document = Jsoup.connect(url).userAgent("your browser identification").get();
			         
			         Elements elements = document.select("*");

			         for (Element element : elements) {
			             if (!element.ownText().isEmpty()) {
			                 System.out.println(
			                     "TAG: " + element.tagName()
			                     + " | CLASS: " + element.className()
			                     + " | TEXT: " + element.ownText()
			                 );
			             }
			         }
			         
			         System.out.println("FINAL URL: " + document.location());

			         Element redirectLink = document.selectFirst("a");

			         if (redirectLink != null) {
			             System.out.println("REDIRECT LINK: " + redirectLink.absUrl("href"));
			         }
			         
			         //String translation = document.select("p").text();
			         //outputText.setText(translation);
			         System.out.println("PAGE TITLE: " + document.title());

			         System.out.println("PAGE TEXT: " + document.body().text());

			         System.out.println("PARAGRAPH TEXT: " + document.select("p").text());

			         System.out.println("HTML SOURCE: " + document.html());
			         
			         System.out.println("HTML LENGTH: " + document.html().length());

			         System.out.println("HTML PREVIEW: "
			                 + document.html().substring(
			                     0,
			                     Math.min(1500, document.html().length())
			                 ));
			         
			         Elements scripts = document.select("script");

			         System.out.println("NUMBER OF SCRIPTS: " + scripts.size());

			         Elements noscripts = document.select("noscript");

			         System.out.println("NUMBER OF NOSCRIPT ELEMENTS: " + noscripts.size());
			         
			         int count = 1;

			         for (Element script : scripts) {

			             String scriptText = script.html();

			             System.out.println("SCRIPT " + count);
			             System.out.println("LENGTH: " + scriptText.length());

			             System.out.println(scriptText.substring(
			                 0, Math.min(200, scriptText.length())
			             ));

			             count++;
			         }
			         
			         String pageText = document.body().text();

			         System.out.println("CONTAINS BUENOS: "
			                 + pageText.toLowerCase().contains("buenos"));

			         System.out.println("CONTAINS DIAS: "
			                 + pageText.toLowerCase().contains("días"));

			         System.out.println("BODY TEXT LENGTH: "
			                 + pageText.length());
			         
			         System.out.println("JAVA VERSION: " + System.getProperty("java.version"));
			         JOptionPane.showMessageDialog(null, "My Goodness, this is so concise. but also not working fully!");
			       }
			       catch (java.io.IOException e1) {
			           System.out.println(e1.getMessage());
			           e1.printStackTrace();
			       }
			}
		});
		
		translateButtonPanel = new JPanel();
		translateButtonPanel.setPreferredSize(new Dimension(750, 80));
		translateButtonPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, false));
		translateButtonPanel.add(translateButton);
		
		outputText = new JLabel();
		outputText.setText(translatedText);
		outputText.setFont(new Font("Verdana", 1, 20));
		
		outputPanel = new JPanel();
		outputPanel.setPreferredSize(new Dimension(750, 200));
		outputPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2, false));
		outputPanel.add(outputText);
		
		main.add(inputNamePanel);
		main.add(inputPanel);
		main.add(translateButtonPanel);
		main.add(outputPanel);
		
		frame.add(main);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setTitle("Language Translator");
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
	
	public static void main (String[] args) {
		
		//new LanguageTranslatorApp();
		
		System.out.println("JAVA VERSION: " + System.getProperty("java.version"));

	    LanguageTranslatorApp app = new LanguageTranslatorApp();

	    app.testSelenium();
	}
	
	public void testJsoup() {

	    try {

	        String url = "https://example.com";

	        Document document = Jsoup.connect(url).get();

	        System.out.println(document.title());
	        
	        System.out.println("Title: " + document.title());

	        System.out.println("Text: " + document.body().text());

	        System.out.println("HTML: " + document.html());

	    } catch (IOException e) {

	        e.printStackTrace();

	    }
	}
	
	public void testSelenium() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://www.google.com");

	    System.out.println("PAGE TITLE: " + driver.getTitle());
	    
	    String pageText = driver.findElement(By.tagName("body")).getText();

	    System.out.println(pageText);

	    driver.quit();
	}
}


