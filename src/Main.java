import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Series series = new Series();
        int option;

        System.out.println("LATEST SERIES- 2025");
//prompts the user for a response
        System.out.println("**********************************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit: ");


//Menu will launch if user enters 1
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series");
        System.out.println("(3) Update a series");
        System.out.println("(4) Delete a series");
        System.out.println("(5) Print series report");
        System.out.println("(6) Exit series application");
        System.out.println("Option: ");


        System.out.println("Select one of the following menu items: ");
        option = scanner.nextInt();
       while(option==1||option==2 ||option==3 ||option==4 ||option==5||option==6){
            
            if(option==1){
                series.captureSeries();
            }
            else if (option==2){
                series.searchSeries();
            }

            else if (option==3){
                series.updateSeries();
            }
            else if (option==4){
                series.deleteSeries();
            }
            else if (option==5){
                series.seriesReport();
            }
            else {
                series.exitSeriesApplication();
                return;
            }
        }


                




                

    }

}