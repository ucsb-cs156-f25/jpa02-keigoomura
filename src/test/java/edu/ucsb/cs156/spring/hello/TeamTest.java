package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_same_object() {
        assert(team.equals(team));
    }

    @Test
    public void equals_returns_false_for_different_class() {
        assert(!team.equals("Different Class"));
    }

    @Test
    public void equals_returns_false_for_different_team_name() {
        Team t = new Team("Different Team");
        assert(!team.equals(t));
    }

    @Test
    public void equals_returns_false_for_different_members() {
        Team t = new Team(team.getName());
        t.addMember("Bob");
        assert(!team.equals(t));
    }

    @Test 
    public void equals_returns_false_for_different_team_and_members() {
        Team t = new Team("Different Team");
        t.addMember("Bob");
        assert(!team.equals(t)); 
    }

    @Test
    public void hash_code_is_equal() {
        Team t = new Team("Different Team");
        int result = t.hashCode();
        assertEquals(480402981, result);
    }
}
