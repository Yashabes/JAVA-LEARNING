import java.sql.*;
public class Demojdbc {
    public static void main(String[] args)throws Exception {

        String url = "jdbc:postgresql://localhost:5432/Demo";
        String uname = "postgres";
        String pass = "Htcpc#05";
        int sid = 6;
        String sname = "{Queen}";
        int marks = 30;

        //String query = "SELECT * FROM public.\"Student\" where sid=1";//THIS IS ALSO FOR ONE

        //String query = "SELECT * FROM public.\"Student\"";//THIS IS FOR MULTIPLE VALUES FETCHING

        //String sql = "INSERT INTO public.\"Student\" VALUES ('{Aakarsh}', 5, 47)";//INSERTING A VALUE

        //String Upsql = "UPDATE public.\"Student\" SET \"Name\" = '{Vrohi}', marks = 47 WHERE sid = 5";// UPDATION

        //String sql = "INSERT INTO public.\"Student\" VALUES ('" + sname + "'," + sid + "," + marks + ")";//variable insertion

        //String sql = "DELETE FROM public.\"Student\" WHERE sid=5";//deletion

        String sql = "INSERT INTO public.\"Student\" VALUES(?::char[],?,?)";
        Class.forName("org.postgresql.Driver");//not compulsary
        Connection con = DriverManager.getConnection(url,uname,pass);
        System.out.println("Connected to database successfully");
        //Statement stmt = con.createStatement(); commented for preparedstatement


        //USE OF PREPARED STATEMENT
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1,sname);
        pst.setInt(2,sid);
        pst.setInt(3,marks);
        pst.execute();
        con.close();

         //ResultSet rs = stmt.executeQuery(query);THIS Is for FETCH ONLY

        //System.out.println(rs.next()); RETURN TRUE OR FALSE
        //FOR SINGLE ELEMENT FETCH
        //rs.next();
        //String name = rs.getString("Name");
        //System.out.println("Name of a student is:"+name);
        //con.close();
        //System.out.println("Connection closed successfully");
        //FOR MULTIPLE ELEMENTS FETCH
//        while(rs.next()){
//            System.out.print(rs.getString(1)+"-");
//            System.out.print(rs.getInt(2)+"-");
//            System.out.println(rs.getInt(3));
//        }
//        con.close();
//        System.out.println("Connection closed successfully");


        //INSERTING
//        boolean status = stmt.execute(sql);
//        System.out.println(status);
//        con.close();
//        System.out.println("Connection closed successfully");

        //UPDATING
//        boolean status = stmt.execute(Upsql);
//        System.out.println(status);
//        con.close();
//        System.out.println("Connection closed successfully");

        //DELETE
//        boolean status = stmt.execute(sql);
//        System.out.println(status);
//        con.close();
//        System.out.println("Connection closed successfully");
    }
}
