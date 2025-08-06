package com.comunus.sales.config;


public  class WebClientResponse {
        private final int statusCode;
        private final String body;

        public WebClientResponse(int statusCode, String body) {
            this.statusCode = statusCode;
            this.body = body;
        }

        public int getStatusCode() {
            return statusCode;
        }

        public String getBody() {
            return body;
        }

		@Override
		public String toString() {
			return "WebClientResponse [statusCode=" + statusCode + ", body=" + body + "]";
		}
        
        
    }