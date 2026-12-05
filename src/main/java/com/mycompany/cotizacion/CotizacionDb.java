package com.mycompany.cotizacion;

import java.sql.* ;
import javax.swing.table.DefaultTableModel;
public class CotizacionDb implements dbMetodos {
    private String MYSQLDRIVE;
    private String SQLURLDB;
    private Connection conexion;
    private PreparedStatement  sqlConsulta;
    private ResultSet registro;
    private String consulta;

    // constructor
    public CotizacionDb(){
    this.MYSQLDRIVE ="com.mysql.jdbc.Driver";
    this.SQLURLDB = "jdbc:mysql://localhost:3306/sistemas?user=cotizacion&password=123456";

    }

    // implementar los metodos de la interface de dbMetodos
    @Override
    public boolean abrir() {
        boolean exito = false;
        try {
            // abrir la base de datos

                this.conexion = DriverManager.getConnection(SQLURLDB);
                exito= true;

            } catch(SQLException e){ exito=false;}

        return exito;

    }

     @Override
     public boolean cerrar() {
         boolean exito= false;
        try {
            if(!conexion.isClosed()){
             conexion.close();
             exito = true;
            }

        } catch(SQLException e) {  exito = false;}
      return exito;
     }

    @Override
    public int insertar(Object obj) {
        Cotizacion  cot = (Cotizacion) obj;
        int id=0;
        try {
            this.abrir();
            this.consulta= "INSERT INTO cotizacion(numCotizacion,descripcion,"
                    + "precio,porcentaje,plazos,fecha,status)" +
                    "value(?,?,?,?,?,?,?);";

            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consultas

            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date;
            this.sqlConsulta.setInt(7, cot.getStatus());

            id = this.sqlConsulta.executeUpdate();
            this.cerrar();

        } catch(SQLException e ){

         System.out.println("Surgio un error " + e.getMessage());
         id=-1 ;

        }

       return id;

    }

    @Override
    public int actualizar(Object obj) {

         Cotizacion  cot = (Cotizacion) obj;
        int id=0;
        try {
            this.abrir();
            this.consulta= "update cotizacion set numCotizacion = ?, descripcion = ?,"
                    + "precio = ? , porcentaje = ? , plazos = ?," +
                    "fecha = ?, status =? where idCotizacion =  ?" ;


            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            // agregar valores a la consultas

            this.sqlConsulta.setString(1, cot.getNumCotizacion());
            this.sqlConsulta.setString(2, cot.getDescripcion());
            this.sqlConsulta.setFloat(3, cot.getPrecio());
            this.sqlConsulta.setFloat(4, cot.getPorcentaje());
            this.sqlConsulta.setInt(5, cot.getPlazos());
            this.sqlConsulta.setDate(6, cot.getFecha());
            // nota la fecha debe de ser del paquete java.sql.Date;
            this.sqlConsulta.setInt(7, cot.getStatus());
            this.sqlConsulta.setInt(8, cot.getIdCotizacion());

            id = this.sqlConsulta.executeUpdate();
            this.cerrar();

        } catch(SQLException e ){

        System.out.println("Surgio un error " + e.getMessage());
        id=-1 ;
        }
       return id;
    }

    @Override
    public int habilitar(int id) {
        int  idres=0;
        try {
            this.abrir();
            this.consulta = "update cotizacion set status = ? where idCotizacion= ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 0);
            this.sqlConsulta.setInt(2, id);
            idres=this.sqlConsulta.executeUpdate();
            this.cerrar();

        } catch(SQLException e){
            System.err.println( "Surgio un error " + e.getMessage());
            idres= -1;
        }
         return idres;
        }
    @Override
    public int deshabilitar(int id) {
    int  idres=0;
        try {
            this.abrir();
            this.consulta = "update cotizacion set status = ? where idCotizacion= ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setInt(1, 1);
            this.sqlConsulta.setInt(2, id);
            idres=this.sqlConsulta.executeUpdate();
            this.cerrar();
        } catch(SQLException e){
            System.err.println( "Surgio un error " + e.getMessage());
            idres= -1;
        }
         return idres;
        }

    @Override
    public Object buscarId(int id) {
        return null; // no se utiliza en este proyecto
    }

    @Override
    public ResultSet buscarActivos() {
        try {
            this.abrir();
            this.consulta = "select * from cotizacion where status = 0";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.registro = this.sqlConsulta.executeQuery();
        } catch(SQLException e){
            System.err.println( "Surgio un error " + e.getMessage());
            this.registro = null;
        }
        return this.registro;
    }

    @Override
    public ResultSet buscarNoActivos() {
        try {
            this.abrir();
            this.consulta = "select * from cotizacion where status = 1";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.registro = this.sqlConsulta.executeQuery();
        } catch(SQLException e){
            System.err.println( "Surgio un error " + e.getMessage());
            this.registro = null;
        }
        return this.registro;
    }

    @Override
    public int borrar(int id) {
        return 0; // no se utiliza: se usa habilitar/deshabilitar (baja logica)
    }

    @Override
    public Object buscar(String num) {
        Cotizacion cot = null;
        try {
            this.abrir();
            this.consulta = "select * from cotizacion where numCotizacion = ?";
            this.sqlConsulta = this.conexion.prepareStatement(this.consulta);
            this.sqlConsulta.setString(1, num);
            this.registro = this.sqlConsulta.executeQuery();
            if(this.registro.next()){
                cot = new Cotizacion(this.registro.getInt("idCotizacion"),
                        this.registro.getString("numCotizacion"),
                        this.registro.getString("descripcion"),
                        this.registro.getFloat("porcentaje"),
                        this.registro.getFloat("precio"),
                        this.registro.getInt("plazos"),
                        this.registro.getDate("fecha"),
                        this.registro.getInt("status"));
            }
            this.cerrar();
        } catch(SQLException e){
            System.err.println( "Surgio un error " + e.getMessage());
        }
        return cot;
    }

    public DefaultTableModel mostrarTabla(int status){
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Num. Cotizacion");
        modelo.addColumn("Descripcion");
        modelo.addColumn("Precio");
        modelo.addColumn("Plazos");
        if(status == 0) this.registro = this.buscarActivos();
        else this.registro = this.buscarNoActivos();
        try {
            if(this.registro != null){
                while(this.registro.next()){
                    modelo.addRow(new Object[]{ this.registro.getString("numCotizacion"),
                        this.registro.getString("descripcion"),
                        this.registro.getFloat("precio"),
                        this.registro.getInt("plazos")});
                }
            }
            this.cerrar();
        } catch(SQLException e){
            System.err.println( "Surgio un error " + e.getMessage());
        }
        return modelo;
    }
}
