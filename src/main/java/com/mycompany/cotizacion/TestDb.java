package com.mycompany.cotizacion;

public class TestDb {

    public static void main(String[] args) {
        CotizacionDb db = new CotizacionDb();
        if(db.abrir()) System.out.println("Se conecto a la base de datos");
        else System.out.println("No se pudo conectar a la base de datos");
    }
}
