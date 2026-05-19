package test;

import com.student.utils.InputValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for InputValidator class.
 * Tests all validation methods.
 */
public class InputValidatorTest {

    // InputValidator object used in all tests
    private InputValidator validator;

    /**
     * Runs before every test.
     * Creates a fresh InputValidator object.
     */
    @BeforeEach
    void setup() {
        validator = new InputValidator();
    }

    // NAME VALIDATION TESTS

    /**
     * Test 1 - Valid name passes.
     * Positive test case.
     */
    @Test
    void testValidName_Success() {
        assertTrue(validator.isValidName("Arun Kumar"));
    }

    /**
     * Test 2 - Single word name passes.
     * Positive test case.
     */
    @Test
    void testValidName_SingleWord_Success() {
        assertTrue(validator.isValidName("Arun"));
    }

    /**
     * Test 3 - Empty name fails.
     * Negative test case.
     */
    @Test
    void testValidName_Empty_Fails() {
        assertFalse(validator.isValidName(""));
    }

    /**
     * Test 4 - Name with numbers fails.
     * Negative test case.
     */
    @Test
    void testValidName_WithNumbers_Fails() {
        assertFalse(validator.isValidName("Arun123"));
    }

    /**
     * Test 5 - Null name fails.
     * Negative test case.
     */
    @Test
    void testValidName_Null_Fails() {
        assertFalse(validator.isValidName(null));
    }

    // AGE VALIDATION TESTS

    /**
     * Test 6 - Valid age passes.
     * Positive test case.
     */
    @Test
    void testValidAge_Success() {
        assertTrue(validator.isValidAge(20));
    }

    /**
     * Test 7 - Age 1 passes.
     * Positive test case.
     */
    @Test
    void testValidAge_MinAge_Success() {
        assertTrue(validator.isValidAge(1));
    }

    /**
     * Test 8 - Age 100 passes.
     * Positive test case.
     */
    @Test
    void testValidAge_MaxAge_Success() {
        assertTrue(validator.isValidAge(100));
    }

    /**
     * Test 9 - Age 0 fails.
     * Negative test case.
     */
    @Test
    void testValidAge_Zero_Fails() {
        assertFalse(validator.isValidAge(0));
    }

    /**
     * Test 10 - Negative age fails.
     * Negative test case.
     */
    @Test
    void testValidAge_Negative_Fails() {
        assertFalse(validator.isValidAge(-5));
    }

    /**
     * Test 11 - Age above 100 fails.
     * Negative test case.
     */
    @Test
    void testValidAge_Above100_Fails() {
        assertFalse(validator.isValidAge(101));
    }

    // EMAIL VALIDATION TESTS

    /**
     * Test 12 - Valid email passes.
     * Positive test case.
     */
    @Test
    void testValidEmail_Success() {
        assertTrue(validator.isValidEmail("arun@gmail.com"));
    }

    /**
     * Test 13 - Email without @ fails.
     * Negative test case.
     */
    @Test
    void testValidEmail_WithoutAt_Fails() {
        assertFalse(validator.isValidEmail("arungmail.com"));
    }

    /**
     * Test 14 - Email without dot fails.
     * Negative test case.
     */
    @Test
    void testValidEmail_WithoutDot_Fails() {
        assertFalse(validator.isValidEmail("arun@gmailcom"));
    }

    /**
     * Test 15 - Empty email fails.
     * Negative test case.
     */
    @Test
    void testValidEmail_Empty_Fails() {
        assertFalse(validator.isValidEmail(""));
    }

    /**
     * Test 16 - Null email fails.
     * Negative test case.
     */
    @Test
    void testValidEmail_Null_Fails() {
        assertFalse(validator.isValidEmail(null));
    }

    // PHONE VALIDATION TESTS

    /**
     * Test 17 - Valid phone passes.
     * Positive test case.
     */
    @Test
    void testValidPhone_Success() {
        assertTrue(validator.isValidPhone("9876543210"));
    }

    /**
     * Test 18 - Phone with less than 10 digits fails.
     * Negative test case.
     */
    @Test
    void testValidPhone_LessThan10Digits_Fails() {
        assertFalse(validator.isValidPhone("98765432"));
    }

    /**
     * Test 19 - Phone with more than 10 digits fails.
     * Negative test case.
     */
    @Test
    void testValidPhone_MoreThan10Digits_Fails() {
        assertFalse(validator.isValidPhone("98765432101"));
    }

    /**
     * Test 20 - Phone with letters fails.
     * Negative test case.
     */
    @Test
    void testValidPhone_WithLetters_Fails() {
        assertFalse(validator.isValidPhone("987654321A"));
    }

    /**
     * Test 21 - Empty phone fails.
     * Negative test case.
     */
    @Test
    void testValidPhone_Empty_Fails() {
        assertFalse(validator.isValidPhone(""));
    }

    // GRADE VALIDATION TESTS

    /**
     * Test 22 - Valid grade A passes.
     * Positive test case.
     */
    @Test
    void testValidGrade_A_Success() {
        assertTrue(validator.isValidGrade("A"));
    }

    /**
     * Test 23 - Valid grade B passes.
     * Positive test case.
     */
    @Test
    void testValidGrade_B_Success() {
        assertTrue(validator.isValidGrade("B"));
    }

    /**
     * Test 24 - Valid grade F passes.
     * Positive test case.
     */
    @Test
    void testValidGrade_F_Success() {
        assertTrue(validator.isValidGrade("F"));
    }

    /**
     * Test 25 - Invalid grade fails.
     * Negative test case.
     */
    @Test
    void testValidGrade_Invalid_Fails() {
        assertFalse(validator.isValidGrade("Z"));
    }

    /**
     * Test 26 - Empty grade fails.
     * Negative test case.
     */
    @Test
    void testValidGrade_Empty_Fails() {
        assertFalse(validator.isValidGrade(""));
    }

    // STUDENT ID VALIDATION TESTS

    /**
     * Test 27 - Valid student ID passes.
     * Positive test case.
     */
    @Test
    void testValidStudentId_Success() {
        assertTrue(validator.isValidStudentId("STU-001"));
    }

    /**
     * Test 28 - Student ID without prefix fails.
     * Negative test case.
     */
    @Test
    void testValidStudentId_WithoutPrefix_Fails() {
        assertFalse(validator.isValidStudentId("001"));
    }

    /**
     * Test 29 - Empty student ID fails.
     * Negative test case.
     */
    @Test
    void testValidStudentId_Empty_Fails() {
        assertFalse(validator.isValidStudentId(""));
    }

    /**
     * Test 30 - Null student ID fails.
     * Negative test case.
     */
    @Test
    void testValidStudentId_Null_Fails() {
        assertFalse(validator.isValidStudentId(null));
    }
}