import model.Alumno;
import model.AlumnoColegio;
import model.Asignatura;
import model.ProfesorColegio;

public class MainColegio {

    public static void main(String[] args) {
        AlumnoColegio alumno = new AlumnoColegio();
        alumno.matricularse(new Asignatura(1L));
        alumno.matricularse(new Asignatura(2L));
        alumno.matricularse(new Asignatura(3L));
        alumno.matricularse(new Asignatura(4L));
        alumno.matricularse(new Asignatura(5L));
        ProfesorColegio profesorColegio = new ProfesorColegio();
        profesorColegio.ponerNotas(alumno);
        alumno.mostrarNotas();

        // alumno.matricularse(new Asignatura(1L));

    }
}
