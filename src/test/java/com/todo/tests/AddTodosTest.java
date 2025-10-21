package com.todo.tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.todo.page.TodosPage;
import com.todo.utils.Setup;

public class AddTodosTest extends Setup {

	public AddTodosTest() throws IOException {
		super();
	}
	
	
	TodosPage todosPage;
	
	@Test(priority = 1)
	public void iAddTodo() throws IOException {
		
		todosPage =  new TodosPage();
		
		//step 1
		boolean fieldTodo = todosPage.isElementDisplayed(TodosPage.inputField);
		Assert.assertTrue(fieldTodo);
		
		//step 2
		todosPage.submitTodo(prop.getProperty("todo1"));
		
		//step 3
		String todoText = todosPage.checkElementContain(TodosPage.textTodo);
		Assert.assertTrue(todoText.contains(prop.getProperty("todo1")));
		
		//step 4
		boolean box = todosPage.isElementSelected(TodosPage.checkbox);
		Assert.assertFalse(box);
		
		
	}

}
