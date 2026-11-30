package model;

public class ProfesorColegio {

    public void ponerNotas(AlumnoColegio alumno) {
        // PONGO NOTAS EN TODAS LAS ASIGNATURAS DEL ALUMNO
        // alumno.getListaMatriculas()
        /*for (int i = 0; i < alumno.getListaMatriculas().size(); i++) {
            Asignatura item = alumno.getListaMatriculas().get(i);
            item.setNota((int) (Math.random()*10)+1);
        }*/
        /*for (Asignatura asignatura: alumno.getListaMatriculas()) {
            asignatura.setNota((int) (Math.random()*10)+1);
        }*/
        alumno.getListaMatriculas().forEach(item-> item.setNota((int) (Math.random()*10)+1));
    }

    public double calcularMedia(AlumnoColegio alumno) {

        double media = 0;
        /*for (int i = 0; i < alumno.getListaMatriculas().size(); i++) {
            media += alumno.getListaMatriculas().get(i).getNota();
        }*/

        /*for (Asignatura item:
             alumno.getListaMatriculas()) {
            media += item.getNota();
        }*/

        // alumno.getListaMatriculas().forEach(item->media+=item.getNota());

        // return media/alumno.getListaMatriculas().size();
        return alumno.getListaMatriculas().stream().mapToDouble(Asignatura::getNota).average().orElse(0.0);
    }
}
