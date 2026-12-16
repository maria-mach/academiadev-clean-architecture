package com.academiadev.main;

import com.academiadev.application.repositories.CourseRepository;
import com.academiadev.application.repositories.EnrollmentRepository;
import com.academiadev.application.repositories.SupportTicketQueue;
import com.academiadev.application.repositories.UserRepository;
import com.academiadev.application.usecases.AbrirTicketUseCase;
import com.academiadev.application.usecases.AlterarPlanoAlunoUseCase;
import com.academiadev.application.usecases.AlterarStatusCursoUseCase;
import com.academiadev.application.usecases.AtenderTicketUseCase;
import com.academiadev.application.usecases.AtualizarProgressoUseCase;
import com.academiadev.application.usecases.AutenticarUsuarioUseCase;
import com.academiadev.application.usecases.CancelarMatriculaUseCase;
import com.academiadev.application.usecases.ConsultarCatalogoCursosUseCase;
import com.academiadev.application.usecases.ConsultarMatriculasAlunoUseCase;
import com.academiadev.application.usecases.GerarRelatorioAlunoComMaisMatriculasUseCase;
import com.academiadev.application.usecases.GerarRelatorioAlunosPorPlanoUseCase;
import com.academiadev.application.usecases.GerarRelatorioCursosPorNivelUseCase;
import com.academiadev.application.usecases.GerarRelatorioInstrutoresAtivosUseCase;
import com.academiadev.application.usecases.GerarRelatorioMediaProgressoUseCase;
import com.academiadev.application.usecases.ListarAlunosUseCase;
import com.academiadev.application.usecases.ListarTodasMatriculasUseCase;
import com.academiadev.application.usecases.ListarTodosCursosUseCase;
import com.academiadev.application.usecases.MatricularAlunoUseCase;
import com.academiadev.infrastructure.persistence.CourseRepositoryEmMemoria;
import com.academiadev.infrastructure.persistence.EnrollmentRepositoryEmMemoria;
import com.academiadev.infrastructure.persistence.SupportTicketQueueEmMemoria;
import com.academiadev.infrastructure.persistence.UserRepositoryEmMemoria;
import com.academiadev.infrastructure.ui.ConsoleController;
import com.academiadev.infrastructure.ui.ConsoleView;
import com.academiadev.infrastructure.utils.GenericCsvExporter;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 1. Instanciacao das implementacoes concretas de persistencia (Infrastructure)
        CourseRepository courseRepository = new CourseRepositoryEmMemoria();
        UserRepository userRepository = new UserRepositoryEmMemoria();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepositoryEmMemoria();
        SupportTicketQueue supportTicketQueue = new SupportTicketQueueEmMemoria();

        // 2. Carga dos dados iniciais em memoria
        InitialData.populate(courseRepository, userRepository, enrollmentRepository, supportTicketQueue);

        // 3. Instanciacao dos casos de uso com Injecao de Dependencia via construtor (Application)
        AutenticarUsuarioUseCase autenticarUsuarioUseCase =
                new AutenticarUsuarioUseCase(userRepository);
        ConsultarCatalogoCursosUseCase consultarCatalogoCursosUseCase =
                new ConsultarCatalogoCursosUseCase(courseRepository);
        AbrirTicketUseCase abrirTicketUseCase =
                new AbrirTicketUseCase(supportTicketQueue);
        AlterarStatusCursoUseCase alterarStatusCursoUseCase =
                new AlterarStatusCursoUseCase(courseRepository);
        AlterarPlanoAlunoUseCase alterarPlanoAlunoUseCase =
                new AlterarPlanoAlunoUseCase(userRepository);
        AtenderTicketUseCase atenderTicketUseCase =
                new AtenderTicketUseCase(supportTicketQueue);
        ListarTodosCursosUseCase listarTodosCursosUseCase =
                new ListarTodosCursosUseCase(courseRepository);
        ListarAlunosUseCase listarAlunosUseCase =
                new ListarAlunosUseCase(userRepository);
        ListarTodasMatriculasUseCase listarTodasMatriculasUseCase =
                new ListarTodasMatriculasUseCase(enrollmentRepository);
        MatricularAlunoUseCase matricularAlunoUseCase =
                new MatricularAlunoUseCase(courseRepository, enrollmentRepository);
        ConsultarMatriculasAlunoUseCase consultarMatriculasAlunoUseCase =
                new ConsultarMatriculasAlunoUseCase(enrollmentRepository);
        AtualizarProgressoUseCase atualizarProgressoUseCase =
                new AtualizarProgressoUseCase(courseRepository, enrollmentRepository);
        CancelarMatriculaUseCase cancelarMatriculaUseCase =
                new CancelarMatriculaUseCase(courseRepository, enrollmentRepository);
        GerarRelatorioCursosPorNivelUseCase relatorioCursosPorNivelUseCase =
                new GerarRelatorioCursosPorNivelUseCase(courseRepository);
        GerarRelatorioInstrutoresAtivosUseCase relatorioInstrutoresAtivosUseCase =
                new GerarRelatorioInstrutoresAtivosUseCase(courseRepository);
        GerarRelatorioAlunosPorPlanoUseCase relatorioAlunosPorPlanoUseCase =
                new GerarRelatorioAlunosPorPlanoUseCase(userRepository);
        GerarRelatorioMediaProgressoUseCase relatorioMediaProgressoUseCase =
                new GerarRelatorioMediaProgressoUseCase(enrollmentRepository);
        GerarRelatorioAlunoComMaisMatriculasUseCase relatorioAlunoComMaisMatriculasUseCase =
                new GerarRelatorioAlunoComMaisMatriculasUseCase(enrollmentRepository);

        // 4. Instanciacao da UI e utilitarios (Infrastructure)
        ConsoleView view = new ConsoleView();
        GenericCsvExporter csvExporter = new GenericCsvExporter();

        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleController controller = new ConsoleController(
                    scanner,
                    view,
                    csvExporter,
                    autenticarUsuarioUseCase,
                    consultarCatalogoCursosUseCase,
                    abrirTicketUseCase,
                    alterarStatusCursoUseCase,
                    alterarPlanoAlunoUseCase,
                    atenderTicketUseCase,
                    listarTodosCursosUseCase,
                    listarAlunosUseCase,
                    listarTodasMatriculasUseCase,
                    matricularAlunoUseCase,
                    consultarMatriculasAlunoUseCase,
                    atualizarProgressoUseCase,
                    cancelarMatriculaUseCase,
                    relatorioCursosPorNivelUseCase,
                    relatorioInstrutoresAtivosUseCase,
                    relatorioAlunosPorPlanoUseCase,
                    relatorioMediaProgressoUseCase,
                    relatorioAlunoComMaisMatriculasUseCase);

            controller.start();
        }
    }
}
