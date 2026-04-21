package Base;

import Payload.location;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class sumvalidation {

    @Test
    public void add() {
        int sum = 0;

        JsonPath js = new JsonPath(location.courseprice());
        int count = js.getInt("courses.size()");

        // multiplies price * copies and compares with purchase amount
        for (int i = 0; i < count; i++) {

            int prices = js.getInt("courses[" + i + "].price");
            int copies = js.getInt("courses[" + i + "].copies");

            int totalamount = prices * copies;
            System.out.println(totalamount);

            sum = sum + totalamount;
        }

        System.out.println(sum);

        int purchaseamount = js.getInt("dashboard.purchaseAmount");

        Assert.assertEquals(sum, purchaseamount);
    }
}