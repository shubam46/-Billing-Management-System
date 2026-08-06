import com.mashape.unirest.http.HttpResponse;
import com.mashape.unirest.http.Unirest;
import com.mashape.unirest.http.exceptions.UnirestException;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;

public class myclient {

    public static String adminlogin(String email, String pass) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/adminlogin")
                    .queryString("email", email)
                    .queryString("pass", pass)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
            ans = "Connection error: Backend server is not responding on Port 9000. Please start Serveronoff first!";
        }
        return ans;
    }

    public static String addcategory(String name, String desc, File photo) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.post("http://localhost:9000/addcategory")
                    .queryString("name", name)
                    .queryString("desc", desc)
                    .field("photo", photo)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String getcategory() {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/getcategory")
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String addproduct(String Name, String Catid, String Desc, String Price, String Qty, File Photo) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.post("http://localhost:9000/addproduct")
                    .queryString("Name", Name)
                    .queryString("Catname", Catid)
                    .queryString("Desc", Desc)
                    .queryString("Price", Price)
                    .queryString("Qty", Qty)
                    .field("Photo", Photo)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            ex.printStackTrace();
        }
        return ans;
    }

    public static String getproduct() {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/getproduct")
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String changepass(String newpass, String oldpass) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/changepass")
                    .queryString("newpf", newpass)
                    .queryString("oldpf", oldpass)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String getproductbill(String name) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/getproductbill")
                    .queryString("cname", name)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String addcart(int id, int qty, int price, String name) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/addcart")
                    .queryString("id", id)
                    .queryString("qty", qty)
                    .queryString("price", price)
                    .queryString("name", name)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String getcart() {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/getcart")
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String pay(String num, String type) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/pay")
                    .queryString("num", num)
                    .queryString("type", type)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String booking() {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/booking")
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String bookingdetail(String val) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/bookingdetail")
                    .queryString("val", val)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }

    public static String delcat(String name) {
        String ans = "";
        try {
            HttpResponse<String> res = Unirest.get("http://localhost:9000/delcat")
                    .queryString("name", name)
                    .asString();
            ans = res.getBody();
        } catch (UnirestException ex) {
            Logger.getLogger(myclient.class.getName()).log(Level.SEVERE, null, ex);
        }
        return ans;
    }
}
