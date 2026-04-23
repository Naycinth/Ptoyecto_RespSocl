package Clase;

import java.time.LocalDate;

public class Ahorro {
private double monto;
private LocalDate fecha;
private String nota;

public Ahorro(LocalDate fecha,double monto , String nota) {
	
	this.monto = monto;
	this.fecha = fecha;
	this.nota = nota;
}

public double getMonto() {
	return monto;
}

public void setMonto(double monto) {
	this.monto = monto;
}

public LocalDate getFecha() {
	return fecha;
}

public void setFecha(LocalDate fecha) {
	this.fecha = fecha;
}

public String getNota() {
	return nota;
}

public void setNota(String nota) {
	this.nota = nota;
}

}
