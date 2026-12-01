import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccesoDB {
	public static ResultSet cargarRs() throws SQLException {

		//workstation id=colegiogsus.mssql.somee.com;packet size=4096;user id=gsus2022_SQLLogin_1;pwd=k1g7yn8m87;data source=colegiogsus.mssql.somee.com;persist security info=False;initial catalog=colegiogsus;TrustServerCertificate=True

		 //String cadenaLocal="jdbc:sqlserver://localhost; DataBase=TUDB; User=gsus; Password=123";

		 String cadenaSomee="jdbc:sqlserver://colegiogsus.mssql.somee.com; DataBase=colegiogsus; User=gsus2022_SQLLogin_1; Password=k1g7yn8m87; TrustServerCertificate=True";

		Connection cn= DriverManager.getConnection(cadenaSomee);

		PreparedStatement ps= cn.prepareStatement("select edad, asistencia, promedio, conducta, apoyo_familiar, abandono from estudiantes_riesgo");

		ResultSet rs= ps.executeQuery();

		return rs;

    }
}
