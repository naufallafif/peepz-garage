package com.garage.backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GarageManagementBackendApplicationTests {

	@Test
	public static void main(String[] args) {

	}

	public class Storage<T> {
		private T data;

		public void setData(T data) {
			this.data = data;
		}

		public T getData() {
			return data;
		}
	}

}
