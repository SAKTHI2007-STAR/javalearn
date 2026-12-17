public class ReportConfig {

    static class Report {
        String title;
        String author;
        int pages;
        String format;
        boolean colour;

        // Telescoping constructors
        Report(String title) {
            this(title, "Unknown");
        }

        Report(String title, String author) {
            this(title, author, 1);
        }

        Report(String title, String author, int pages) {
            this(title, author, pages, "PDF");
        }

        Report(String title, String author, int pages, String format) {
            this(title, author, pages, format, false);
        }

        Report(String title, String author, int pages,
               String format, boolean colour) {
            this.title = title;
            this.author = author;
            this.pages = pages;
            this.format = format;
            this.colour = colour;
        }

        // Static factory methods
        static Report quick(String title) {
            return new Report(title);
        }

        static Report full(String title, String author, int pages) {
            return new Report(title, author, pages);
        }

        // Nested Builder class
        static class Builder {
            String title;
            String author = "Unknown";
            int pages = 1;
            String format = "PDF";
            boolean colour = false;

            Builder(String title) {
                this.title = title;
            }

            Builder author(String author) {
                this.author = author;
                return this;
            }

            Builder pages(int pages) {
                this.pages = pages;
                return this;
            }

            Builder format(String format) {
                this.format = format;
                return this;
            }

            Builder colour(boolean colour) {
                this.colour = colour;
                return this;
            }

            Report build() {
                return new Report(title, author, pages, format, colour);
            }
        }

        void display() {
            System.out.println(title + " | " + author + " | " +
                    pages + " | " + format + " | " + colour);
        }
    }

    public static void main(String[] args) {

        Report telescoping =
                new Report("Java Report", "Arun", 20, "PDF", true);

        Report factory =
                Report.full("Java Report", "Arun", 20);

        Report builder =
                new Report.Builder("Java Report")
                        .author("Arun")
                        .pages(20)
                        .format("PDF")
                        .colour(true)
                        .build();

        System.out.println("Telescoping constructor:");
        telescoping.display();

        System.out.println("Static factory:");
        factory.display();

        System.out.println("Builder:");
        builder.display();

        /*
         * When there are many optional fields, I would choose Builder.
         * It makes object creation readable and avoids many constructors.
         */
    }
}