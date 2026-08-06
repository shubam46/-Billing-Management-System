import com.vmm.JHTTPServer;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class myserver extends JHTTPServer {

    private static myserver instance;

    public myserver(int port) throws IOException {
        super(port);
    }

    public static synchronized void autoStart() {
        if (instance == null) {
            try {
                instance = new myserver(9000);
                System.out.println("Backend HTTP Server started successfully on Port 9000");
            } catch (Exception ex) {
                System.out.println("Port 9000 listener status: " + ex.getMessage());
            }
        }
    }

    public Response serve(String uri, String method, Properties header, Properties parms, Properties files) {
        if (uri.equals("/adminlogin")) {
            String ans = "";
            try {
                String email = parms.getProperty("email");
                String password = parms.getProperty("pass");

                ResultSet rs = Dbloader.executeSql("SELECT * FROM admin where email='" + email + "' and pass='" + password + "'");
                if (rs != null && rs.next()) {
                    ans = "success";
                } else {
                    ans = "fail";
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                ans = "db_error: " + ex.getMessage();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/addcategory")) {
            String ans = "";
            String name = parms.getProperty("name");
            String email = parms.getProperty("desc");
            String photo = saveFileOnServerWithRandomName(files, parms, "photo", "src/myuploads/");

            ResultSet rs = Dbloader.executeSql("select * from categories where name='" + name + "'");
            try {
                if (rs != null && rs.next()) {
                    ans = "fail";
                } else if (rs != null) {
                    rs.moveToInsertRow();
                    rs.updateString("name", name);
                    rs.updateString("desc", email);
                    rs.updateString("photo", "src/myuploads/" + photo);
                    rs.insertRow();
                    ans = "success";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/getcategory")) {
            String ans = "";
            try {
                ResultSet rs = Dbloader.executeSql("select * from categories");
                while (rs != null && rs.next()) {
                    String name = rs.getString("name");
                    String desc = rs.getString("desc");
                    String photo = rs.getString("photo");
                    String row = name + ";;" + desc + ";;" + photo;
                    ans += row + "$";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/addproduct")) {
            String ans = "";
            String Name = parms.getProperty("Name");
            String Catid = parms.getProperty("Catname");
            String Desc = parms.getProperty("Desc");
            int Price = Integer.parseInt(parms.getProperty("Price"));
            int Qty = Integer.parseInt(parms.getProperty("Qty"));
            String Photo = saveFileOnServerWithRandomName(files, parms, "Photo", "src/myuploads/");

            ResultSet rs = Dbloader.executeSql("select * from products where Name ='" + Name + "'");
            try {
                if (rs != null && rs.next()) {
                    ans = "fails";
                } else if (rs != null) {
                    rs.moveToInsertRow();
                    rs.updateString("Name", Name);
                    rs.updateInt("Catid", 2);
                    rs.updateString("Desc", Desc);
                    rs.updateInt("Price", Price);
                    rs.updateInt("Qty", Qty);
                    rs.updateString("Photo", "src/myuploads/" + Photo);
                    rs.insertRow();
                    ans = "success";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/getproduct")) {
            String ans = "";
            try {
                ResultSet rs2 = Dbloader.executeSql("select * from products");
                while (rs2 != null && rs2.next()) {
                    int id = rs2.getInt("id");
                    int pid = rs2.getInt("pid");
                    String Name1 = rs2.getString("Name");
                    String Catid = rs2.getString("Catid");
                    String Desc = rs2.getString("Desc");
                    String Price = rs2.getString("Price");
                    String Qty = rs2.getString("Qty");
                    String Photo = rs2.getString("Photo");
                    String row = Name1 + ";;" + Catid + ";;" + Desc + ";;" + Price + ";;" + Qty + ";;" + Photo + ";;" + id + ";;" + pid;
                    ans += row + "$";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/changepass")) {
            String ans = "";
            String oldpass = parms.getProperty("oldpf");
            String newpass = parms.getProperty("newpf");
            String email = Global.email;
            try {
                ResultSet rs = Dbloader.executeSql("SELECT * FROM admin WHERE email = '" + email + "' AND pass = '" + oldpass + "'");
                if (rs != null && rs.next()) {
                    rs.updateString("pass", newpass);
                    rs.updateRow();
                    ans = "success";
                } else {
                    ans = "fail";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
                ans = ex.toString();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/getproductbill")) {
            String ans = "";
            try {
                ResultSet rs = Dbloader.executeSql("select * from products");
                while (rs != null && rs.next()) {
                    int id = rs.getInt("id");
                    String Name = rs.getString("Name");
                    String Price = rs.getString("Price");
                    String Qty = rs.getString("Qty");
                    String Photo = rs.getString("Photo");
                    String row = Name + ";;" + Price + ";;" + Qty + ";;" + Photo + ";;" + id;
                    ans += row + "$";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
                ans = ex.toString();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/addcart")) {
            String ans = "";
            int pid = Integer.parseInt(parms.getProperty("id"));
            String Name = parms.getProperty("name");
            int Qty = Integer.parseInt(parms.getProperty("qty"));
            int Price = Integer.parseInt(parms.getProperty("price"));
            int uprice = Qty * Price;
            ResultSet rs = Dbloader.executeSql("select * from cart");
            try {
                if (rs != null) {
                    rs.moveToInsertRow();
                    rs.updateInt("pid", pid);
                    rs.updateInt("quantity", Qty);
                    rs.updateInt("Price", uprice);
                    rs.insertRow();
                    ans = "success";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
                ans = ex.toString();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/getcart")) {
            String ans = "";
            try {
                ResultSet rs = Dbloader.executeSql("select p.name,c.* from products p inner join cart c on p.id=c.pid;");
                while (rs != null && rs.next()) {
                    String Name = rs.getString("Name");
                    int quantity = rs.getInt("quantity");
                    int Price = rs.getInt("Price");
                    String row = Name + ";;" + quantity + ";;" + Price;
                    ans += row + "$";
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
                ans = ex.toString();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/pay")) {
            String ans = "";
            int bid = 0;
            String num = parms.getProperty("num");
            String type = parms.getProperty("type");
            int total = Global.gtotal;
            ResultSet rs = Dbloader.executeSql("select * from booking");
            try {
                if (rs != null) {
                    rs.moveToInsertRow();
                    rs.updateString("number", num);
                    rs.updateString("type", type);
                    rs.updateInt("total", total);
                    rs.insertRow();

                    ResultSet rs2 = Dbloader.executeSql("select max(id) as max_id from booking");
                    if (rs2 != null && rs2.next()) {
                        bid = rs2.getInt("max_id");
                    }

                    ResultSet rs3 = Dbloader.executeSql("select * from cart");
                    ResultSet rs4 = Dbloader.executeSql("select * from bookingdetail");
                    while (rs3 != null && rs3.next()) {
                        int pid = rs3.getInt("pid");
                        int quantity = rs3.getInt("quantity");
                        int Price = rs3.getInt("Price");
                        if (rs4 != null) {
                            rs4.moveToInsertRow();
                            rs4.updateInt("pid", pid);
                            rs4.updateInt("quantity", quantity);
                            rs4.updateInt("price", Price);
                            rs4.updateInt("bid", bid);
                            rs4.insertRow();
                        }
                        rs3.deleteRow();
                        ResultSet rs5 = Dbloader.executeSql("select * from products where ID='" + pid + "'");
                        if (rs5 != null && rs5.next()) {
                            int quant = rs5.getInt("Qty");
                            quant -= quantity;
                            rs5.updateInt("Qty", quant);
                            rs5.updateRow();
                        }
                        ans = "success";
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(myserver.class.getName()).log(Level.SEVERE, null, ex);
                ans = ex.getMessage();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/booking")) {
            String ans = "";
            ResultSet rs = Dbloader.executeSql("select * from booking");
            try {
                while (rs != null && rs.next()) {
                    int id = rs.getInt("id");
                    String num = rs.getString("number");
                    String type = rs.getString("type");
                    int total = rs.getInt("total");
                    String row = id + ";;" + num + ";;" + type + ";;" + total;
                    ans += row + "$";
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/bookingdetail")) {
            String ans = "";
            int id = Integer.parseInt(parms.getProperty("val"));
            ResultSet rs = Dbloader.executeSql("select p.name as pname,bd.* from bookingdetail bd inner join products p on bd.pid=p.id where bd.bid='" + id + "'");
            try {
                while (rs != null && rs.next()) {
                    String pname = rs.getString("pname");
                    int quantity = rs.getInt("quantity");
                    int price = rs.getInt("price");
                    String row = pname + ";;" + quantity + ";;" + price;
                    ans += row + "$";
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else if (uri.equals("/delcat")) {
            String ans = "";
            try {
                String name = parms.getProperty("name");
                ResultSet rs = Dbloader.executeSql("select * from categories where name='" + name + "'");
                if (rs != null && rs.next()) {
                    rs.deleteRow();
                    ans = "success";
                } else {
                    ans = "fail";
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            Response res = new Response(HTTP_OK, "text/plain", ans);
            return res;
        } else {
            return null;
        }
    }
}
