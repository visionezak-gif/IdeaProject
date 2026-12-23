import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ResidentTest {

    Resident resident;
    ResidentRepository repository;
    ResidentRepository repositoryTwo;
    ResidentRepository repositoryThree;

    @BeforeEach
    void setUp() {
        repository = new ResidentRepository();
        repositoryTwo = new ResidentRepository();
        repositoryThree = new ResidentRepository();
    }


    @Test
    public void TestThatResidentsCanBeRegisteredAndSaved(){

        repository.create(123, "Vision", "Ezak", "08169973280", "A232");


        assertEquals(1, repository.getNumberOfResidents());
    }

    @Test
    public void TestThatResidentsCanBeRegisteredAndSavedAndCanFindResidentByID(){

        repository.create(123, "Vision", "Ezak", "08169973280", "A232");

        repositoryTwo.create(124, "Deo", "Emmanuel", "08133973280", "A233");

        repositoryTwo.findResidentById(124);
        System.out.println(repositoryTwo.findResidentById(321));

        assertEquals(321, repositoryTwo.getId());
    }



}
