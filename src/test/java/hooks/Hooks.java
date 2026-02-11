//package hooks;
//
//import bases.Base;
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//
//public class Hooks extends Base {
//	
//	@Before
//	public void setUp() {
//		initializeDriver();
//	}
//	
//	@After 
//	public void tearDown() {
//		quitDriver();
//	}
//
//}
//
// 


package hooks;

import bases.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        Base.initializeDriver();
    }

    @After
    public void tearDown() {
        Base.quitDriver();
    }
}

