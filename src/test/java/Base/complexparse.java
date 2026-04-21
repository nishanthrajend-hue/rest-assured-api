package Base;

import Payload.location;
import io.restassured.path.json.JsonPath;

public class complexparse {
    public static void main(String[] args){
        //Raw body parameter are assigned in location class
        //print the number of courses returned by API
        JsonPath js=new JsonPath(location.courseprice());
      int csize= js.getInt("courses.size()");
        System.out.println(csize);

        //print the Purchase Amount

        int totalamount =js.getInt(("dashboard.purchaseAmount"));
        System.out.println(totalamount);

        //print title of the first course
        String firstcourse=js.get("courses[0].title");
        System.out.println(firstcourse);
        int count= js.getInt("courses.size()");

        // print all the course details and Price for the specific courses
        for(int i =0;i <count;i++)
        {
            String coursetitle=js.get("courses["+i+"].title");
            int coursecount =js.get("courses["+i+"].price");
            System.out.println(coursetitle);
            System.out.println(coursecount);
        }

        // print the specific course and print the values of it
        int count1= js.getInt("courses.size()");
         for (int i=0;i<count1;i++)
         {
             String courseselenium=js.get("courses["+i+"].title");
             if (courseselenium.equalsIgnoreCase("Selenium python"))
             {
                 int sele=js.get("courses["+i+"].copies");
                 System.out.println(sele);
             }
             //if course not available
            // else
             //{
                // System.out.println("course not Available");
                // break;

            // }

         }

    }
}
