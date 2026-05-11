    package org.example.project_java_web_n3.model;

    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Getter;
    import lombok.NoArgsConstructor;
    import lombok.Setter;
    import org.springframework.web.bind.support.SessionStatus;

    import java.time.LocalDate;
    import java.time.LocalTime;

    @Entity
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Table(name = "mentoring_sessions")
    public class MentoringSession {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne
        @JoinColumn(name = "student_id")
        private User student;

        @ManyToOne
        @JoinColumn(name = "lecturer_id")
        private Lecturer lecturer;

        private LocalDate sessionDate;
        private LocalTime startTime;

        private String status;

        @OneToOne(mappedBy = "session")
        private AcademicEvaluation evaluation;

        @OneToOne(mappedBy = "session")
        private BorrowingRecord borrowingRecord;
    }
