
import java.util.ArrayList;
import java.util.Scanner;

public class Series extends SeriesModel {


    ArrayList<SeriesModel> seriesList = new ArrayList<>();


    public void captureSeries() {
        SeriesModel seriesModel = new SeriesModel();
        System.out.print("Capture A New Series");
        System.out.println("*****************************************");
        System.out.println("Enter the series id: ");
        seriesID = scanner.nextLine();
        seriesModel.setSeriesID(seriesID);
        System.out.println("Enter the series name:");
        seriesName = scanner.nextLine();
        seriesModel.setSeriesName(seriesName);
        System.out.println("Enter the series age restrictions:");
        seriesAge = scanner.nextInt();
        seriesModel.setSeriesAge(seriesAge);
        while (seriesAge < 2 || seriesAge > 18) {
            System.out.println("You have entered an incorrect series age !!!" +
                    "Please re-enter the series age");
            System.out.println("Enter the series age restrictions:");
            seriesAge = scanner.nextInt();
        }
        System.out.println("Enter the number of episodes for" + getSeriesName() + ":");
        seriesNumberOfEpisodes = scanner.nextInt();
        seriesList.add(seriesModel);
        System.out.println("Series successfully captured!!!");
        System.out.println("Enter(1) to launch menu or any other key to exit");

    }

    public void searchSeries() {
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel seriesModel = seriesList.get(i);
            System.out.println("Enter the series ID to search:");
            seriesID = scanner.next();
            if (seriesModel.getSeriesID() != null && seriesModel.getSeriesID().equals(seriesID)) {
                System.out.println("-----------------------------------------------");
                System.out.println("series ID:" + seriesModel.getSeriesID());
                System.out.println("Series Name:" + seriesModel.getSeriesName());
                System.out.println("series age restriction:" + seriesModel.getSeriesAge());
                System.out.println("Series Number of episode:" + seriesModel.getSeriesNumberOfEpisodes());

            } else {
                System.out.println("series was not found!!!");
            }
        }
    }

    public void updateSeries() {
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel seriesModel = seriesList.get(i);

            System.out.println("Please enter the ID to update:");
            seriesModel.setSeriesID(seriesID);

            System.out.println("Enter the series name: ");
            seriesModel.setSeriesName(seriesName);

            System.out.println("Enter the series age restriction:");
            seriesModel.setSeriesAge(seriesAge);

            System.out.println("Enter number of episode:");
            seriesModel.setSeriesNumberOfEpisodes(seriesNumberOfEpisodes);

        }
    }

    public void deleteSeries() {

            String answer;

            System.out.println("Enter your series ID to Delete");
            seriesID = scanner.nextLine();
            System.out.println("Are you sure you want to delete the series");
            answer=scanner.next();
            if (answer.equals("yes")) {
                if(seriesID.matches(seriesID)){
                    seriesList.clear();
                }
              System.out.println("-------------------------------------------------------------\n"+
                      "Series with series ID: " + getSeriesID() + "\twas deleted!\n" +
                      "-----------------------------------------------------------");

            }
        }

    public void seriesReport() {
        for (int i=0; i<seriesList.size(); i++) {
            SeriesModel seriesModel = seriesList.get(i);

            System.out.println("***************************************************");
            System.out.println("The series name is:" + seriesModel.getSeriesName());
            System.out.println("The series ID : " + seriesModel.getSeriesID());
            System.out.println("The series age restriction is: " + seriesModel.getSeriesAge());
        }

            }


    public void exitSeriesApplication() {
        System.out.println("Exiting application!!!");
    }

}






