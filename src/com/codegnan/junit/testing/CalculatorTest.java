package com.codegnan.junit.testing;

import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.Test;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CalculatorTest {
private Calculator calculator;

@BeforeAll
	void setupAll() {
	System.out.println("@BeforeAll->initialize resources(DB connection)");
}
@AfterAll
void tearDownAll() {
	System.out.println("@AfterAll --> release resources");
}

@BeforeEach
void setup() {
	calculator=new Calculator();
	System.out.println("@BeforeEach--> new calculator object created");
}

@AfterEach
void tearDown() {
	System.out.println("@AfterEach--> clanup after test");
}

//------------------test cases-------------

@Test
@DisplayName("Test Addition with assert equals and assertNotequals")
void testAddition() {
	assertEquals(5,calculator.add(2, 3),"2+3 should be 5");
	assertNotEquals(6,calculator.add(5, 10),"5+10 should not be 6");
}

@Test
@DisplayName("Test substraction with assertTrue/assertFalse")
void testSubtraction() {
	int result=calculator.subtract(10, 5);
	assertTrue(result==5,"10-5 should be 5");
	assertFalse(result<0,"subtraction should not be negative");
}
@Test
@DisplayName("Test division with assertThrows")
void testDivision() {
	assertEquals(2,calculator.divide(10, 5));
	assertThrows(ArithmeticException.class,
			()->calculator.divide(10,0),
			"Division by zero should throw ArithmeticException");
}
@Test
@DisplayName("Test Arra with assertArrayEquals")
void testArray() {
	int[] expected= {2,4,6,8};
	assertArrayEquals(expected,calculator.getEvenNumbers()
			,"Arrays should be match");
}
@Test
@DisplayName("Test Object reference with assertSame / assertNotSame")
void testObjectReferences() {
	Calculator c1=calculator;
	Calculator c2= new Calculator();
	assertSame(calculator,c1,"Both references pointing into the same object ");
	assertNotSame(calculator,c2,"different objects should not be same");
}
@Test
@DisplayName("Test null and not null")
void testNullValues() {
	String str=null;
	String name="Junit";
	assertNull(str,"string should be null");
	assertNotNull(name,"string should not be null");
}
@Test
@DisplayName("")
void testGroupedAssertions() {
	assertAll("Calculator Operations");
}
@Test
@DisplayName("FailExample")
void testFailExample() {
	int value=10;
	if(value<0) {
		fail("value shold not be negative");
	}
}
@Test
@Disabled("Work in progress : multiplication edge cases")
void testDisabled() {
	assertEquals(100,calculator.multiply(10, 10));
}
@ParameterizedTest
@ValueSource(ints= {2,4,6,8})
@DisplayName("parameterized Test for Even numbers")
void testEvenNumbers(int number) {
	assertEquals(0,number%2,number+"should be even");
}
@RepeatedTest(3)
@DisplayName("Repeated test for multiplication")
void testRepeatedMultiplication() {
	assertEquals(12,calculator.multiply(3, 4));
}
}