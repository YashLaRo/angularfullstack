package com.example.payments.entity;

import java.util.List;

public class Form {
	private String id;
	private String name;
	private String type;
	private String placeholder;
	private boolean required;
	 private List<String> values;
	 private String min;
	    private String max;
	    private String pattern;

	 public String getId() {
	        return id;
	    }
	    public void setId(String id) {
	        this.id = id;
	    }

	    // Getter and Setter for name 
	    public String getName() {
	        return name;
	    }
	    public void setName(String name) {
	        this.name = name;
	    }

	    // Getter and Setter for type
	    public String gettype() {
	        return type;
	    }
	    public void settype(String type) {
	        this.type = type;
	    }
		public String getPlaceholder() {
			return placeholder;
		}
		public void setPlaceholder(String placeholder) {
			this.placeholder = placeholder;
		}
		public boolean getRequired() {
			return required;
		}
		public void setRequired(boolean required) {
			this.required = required;
		}
		public List<String>  getValues() {
			return values;
		}
		public void setValues(List values) {
			this.values = values;
		}
		public String getMin() {
			return min;
		}
		public void setMin(String min) {
			this.min = min;
		}
		public String getMax() {
			return max;
		}
		public void setMax(String max) {
			this.max = max;
		}
		public String getPattern() {
			return pattern;
		}
		public void setPattern(String pattern) {
			this.pattern = pattern;
		}
}
