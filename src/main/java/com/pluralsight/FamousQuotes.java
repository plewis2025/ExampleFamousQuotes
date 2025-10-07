package com.pluralsight;

import java.util.Scanner;
public class FamousQuotes {
    public static void main(String[] args) {
        // Create an array of 10 quotes
        String[] quotes = {
                "The only way to do great work is to love what you do. - Steve Jobs",
                "Life is what happens when you're busy making other plans. - John Lennon",
                "To be yourself in a world that is constantly trying to make you something else is the greatest accomplishment. - Ralph Waldo Emerson",
                "In the end, it's not the years in your life that count. It's the life in your years. - Abraham Lincoln",
                "The purpose of life is not to be happy. It is to be useful, to be honorable, to be compassionate. - Ralph Waldo Emerson",
                "You only live once, but if you do it right, once is enough. - Mae West",
                "Success is not final, failure is not fatal: It is the courage to continue that counts. - Winston Churchill",
                "It is never too late to be what you might have been. - George Eliot",
                "The best way to predict the future is to create it. - Peter Drucker",
                "Don’t watch the clock; do what it does. Keep going. - Sam Levenson"
        };

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number between 1 and 10 to select a quote:");
        int quoteNumber = scanner.nextInt();  // 5

        //"You only live once, but if you do it right, once is enough. - Mae West",
        if (quoteNumber >= 1 && quoteNumber <= 10) {
            System.out.println(quotes[quoteNumber - 1]);  // Show the corresponding quote
        } else {
            System.out.println("Invalid number! Please select a number between 1 and 10.");
        }

        scanner.close();
    }
}
