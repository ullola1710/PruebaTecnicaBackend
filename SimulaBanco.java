import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

import org.generation.util.ReciboSaldo;
import org.generation.util.banco.Banco;
import org.generation.util.banco.Cuenta;
import org.generation.util.banco.CuentaCredito;
import org.generation.util.banco.CuentaDebito;
import org.generation.util.extras.TarjetaRegalo;

public class SimulaBanco {
	public static void main(String[] args) throws Exception {
		Calendar calendar = Calendar.getInstance();
		calendar.set(2025, Calendar.MAY, 1);
		Calendar calendarCorte = Calendar.getInstance();
		calendar.set(2025, Calendar.MAY, 31);
		// Fecha limite para CuentaCredito
		Calendar fechaLimite = Calendar.getInstance();
		fechaLimite.set(2025, Calendar.JUNE, 15);
		HashMap<Integer, Cuenta> cuentas = new HashMap<>();

		// cuentas.put(1001, new CuentaDebito(2000, "D8001", calendar.getTime(), "Juan Pérez", 1000));
		// cuentas.put(1002, new CuentaCredito(0, "C7001", calendar.getTime(), "María Díaz", 3000.00, 0.35f, fechaLimite.getTime(), calendarCorte.getTime()));
		// cuentas.put(1003, new CuentaDebito(1500, "D8002", calendar.getTime(), "Jorge Martínez", 1000));
		// cuentas.put(1004, new CuentaCredito(0, "C7002", calendar.getTime(), "Mónica Hernández", 4500.00, 0.35f, fechaLimite.getTime(), calendarCorte.getTime()));

		// System.out.println(cuentas.get(1001));
		// System.out.println(cuentas.get(1002));
		// System.out.println(cuentas.get(1003));
		// System.out.println(cuentas.get(1004));

		// ReciboSaldo.Imprimir(cuentas.get(1001));
		// ReciboSaldo.Imprimir(cuentas.get(1002));
		// ReciboSaldo.Imprimir(cuentas.get(1003));
		// ReciboSaldo.Imprimir(cuentas.get(1004));

		// Banco
		Banco banco = new Banco();
		// Cuentas
		CuentaDebito debito = new CuentaDebito(2000, "D8001", calendar.getTime(), "Juan Pérez", 1000);
		CuentaCredito credito = new CuentaCredito(0, "C7001", calendar.getTime(), "María Díaz", 3000.00, 0.35f,
				fechaLimite.getTime(), calendarCorte.getTime());
		CuentaDebito debito2 = new CuentaDebito(1500, "D8002", calendar.getTime(), "Jorge Martínez", 1000);
		CuentaCredito credito2 = new CuentaCredito(0, "C7002", calendar.getTime(), "Mónica Hernández", 4500.00, 0.35f, fechaLimite.getTime(), calendarCorte.getTime());
		// CuentaCredito credito3 = new CuentaCredito(10000, "C7002", calendar.getTime(), "Mónica Hernández", 400.00, 0.38f, fechaLimite.getTime(), calendarCorte.getTime());

		// Regalo
		TarjetaRegalo regalo = new TarjetaRegalo(1003, 500, "Luisa");

		banco.agregar(debito);
		banco.agregar(debito2);
		banco.agregar(credito);
		banco.agregar(credito2);
		// banco.agregar(credito3);

		// ReciboSaldo.Imprimir(cuentas.get(1001));
		ReciboSaldo.Imprimir(debito);
		ReciboSaldo.Imprimir(debito2);
		ReciboSaldo.Imprimir(credito);
		ReciboSaldo.Imprimir(credito2);
		// ReciboSaldo.Imprimir(credito3);

		ReciboSaldo.Imprimir(regalo);

		banco.reporteFinal();

	}// main
}// class Banco