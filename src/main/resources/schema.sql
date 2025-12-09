-- =====================================================
-- Telecom Order Management System - PostgreSQL Schema
-- =====================================================

-- Drop existing tables (in reverse order of dependencies)
DROP TABLE IF EXISTS TRANSACTION_LOG CASCADE;
DROP TABLE IF EXISTS REQUEST_ITEM CASCADE;
DROP TABLE IF EXISTS REQUEST CASCADE;
DROP TABLE IF EXISTS FLOW_STATE CASCADE;
DROP TABLE IF EXISTS FLOW CASCADE;
DROP TABLE IF EXISTS ACTION_PARAMETER_VALUE CASCADE;
DROP TABLE IF EXISTS ACTION_PARAMETER CASCADE;
DROP TABLE IF EXISTS ACTION CASCADE;
DROP TABLE IF EXISTS PRODUCT_ATTRIBUTE_VALUE CASCADE;
DROP TABLE IF EXISTS PRODUCT_ATTRIBUTE CASCADE;
DROP TABLE IF EXISTS PRODUCT CASCADE;
DROP TABLE IF EXISTS PROCESS_ATTRIBUTE_VALUE CASCADE;
DROP TABLE IF EXISTS PROCESS_ATTRIBUTE CASCADE;
DROP TABLE IF EXISTS OPERATION CASCADE;
DROP TABLE IF EXISTS CHANNEL CASCADE;

-- =====================================================
-- MASTER TABLES
-- =====================================================

-- ACTION Table
CREATE TABLE ACTION (
    action_code VARCHAR(50) PRIMARY KEY,
    action_name VARCHAR(200) NOT NULL,
    implementation_class_path VARCHAR(500) NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE ACTION IS 'Stores action definitions for workflow execution';

-- ACTION_PARAMETER Table
CREATE TABLE ACTION_PARAMETER (
    action_parameter_code VARCHAR(50) PRIMARY KEY,
    action_code VARCHAR(50) NOT NULL,
    action_parameter_name VARCHAR(200) NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_action_param_action FOREIGN KEY (action_code) REFERENCES ACTION(action_code)
);

-- ACTION_PARAMETER_VALUE Table
CREATE TABLE ACTION_PARAMETER_VALUE (
    action_parameter_value_code VARCHAR(50) PRIMARY KEY,
    action_parameter_code VARCHAR(50) NOT NULL,
    value VARCHAR(1000) NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_action_param_value FOREIGN KEY (action_parameter_code) REFERENCES ACTION_PARAMETER(action_parameter_code)
);

-- CHANNEL Table
CREATE TABLE CHANNEL (
    channel_code VARCHAR(50) PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- OPERATION Table
CREATE TABLE OPERATION (
    operation_code VARCHAR(50) PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description VARCHAR(500),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- PRODUCT Table
CREATE TABLE PRODUCT (
    product_code VARCHAR(50) PRIMARY KEY,
    product_desc VARCHAR(500) NOT NULL,
    crm_product_code VARCHAR(50),
    is_active BOOLEAN DEFAULT TRUE,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- PRODUCT_ATTRIBUTE Table
CREATE TABLE PRODUCT_ATTRIBUTE (
    product_attribute_code VARCHAR(50) PRIMARY KEY,
    product_code VARCHAR(50) NOT NULL,
    product_attribute_name VARCHAR(200) NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_product_attr_product FOREIGN KEY (product_code) REFERENCES PRODUCT(product_code)
);

-- PRODUCT_ATTRIBUTE_VALUE Table
CREATE TABLE PRODUCT_ATTRIBUTE_VALUE (
    product_attribute_value_code VARCHAR(50) PRIMARY KEY,
    product_attribute_code VARCHAR(50) NOT NULL,
    value VARCHAR(1000) NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_product_attr_value FOREIGN KEY (product_attribute_code) REFERENCES PRODUCT_ATTRIBUTE(product_attribute_code)
);

-- PROCESS_ATTRIBUTE Table
CREATE TABLE PROCESS_ATTRIBUTE (
    process_attribute_code VARCHAR(50) PRIMARY KEY,
    process_code VARCHAR(50) NOT NULL,
    process_attribute_name VARCHAR(200) NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- PROCESS_ATTRIBUTE_VALUE Table
CREATE TABLE PROCESS_ATTRIBUTE_VALUE (
    process_attribute_value_code VARCHAR(50) PRIMARY KEY,
    process_attribute_code VARCHAR(50) NOT NULL,
    value VARCHAR(1000) NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_process_attr_value FOREIGN KEY (process_attribute_code) REFERENCES PROCESS_ATTRIBUTE(process_attribute_code)
);

-- =====================================================
-- WORKFLOW CONFIGURATION TABLES
-- =====================================================

-- FLOW Table
CREATE TABLE FLOW (
    flow_code VARCHAR(50) PRIMARY KEY,
    product_code VARCHAR(50) NOT NULL,
    process_code VARCHAR(50) NOT NULL,
    operation VARCHAR(50) NOT NULL,
    channel VARCHAR(50) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_flow_product FOREIGN KEY (product_code) REFERENCES PRODUCT(product_code),
    CONSTRAINT fk_flow_operation FOREIGN KEY (operation) REFERENCES OPERATION(operation_code),
    CONSTRAINT fk_flow_channel FOREIGN KEY (channel) REFERENCES CHANNEL(channel_code)
);

-- FLOW_STATE Table
CREATE TABLE FLOW_STATE (
    flow_state_id SERIAL PRIMARY KEY,
    flow_code VARCHAR(50) NOT NULL,
    state_id VARCHAR(50) NOT NULL,
    next_state_id VARCHAR(50),
    result_code VARCHAR(50),
    action_code VARCHAR(50) NOT NULL,
    sequence_order INT,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_flow_state_flow FOREIGN KEY (flow_code) REFERENCES FLOW(flow_code),
    CONSTRAINT fk_flow_state_action FOREIGN KEY (action_code) REFERENCES ACTION(action_code),
    CONSTRAINT uk_flow_state UNIQUE (flow_code, state_id, result_code)
);

-- =====================================================
-- TRANSACTION TABLES
-- =====================================================

-- REQUEST Table
CREATE TABLE REQUEST (
    request_id VARCHAR(50) PRIMARY KEY,
    party_id VARCHAR(50) NOT NULL,
    flow_code VARCHAR(50) NOT NULL,
    process_code VARCHAR(50) NOT NULL,
    operation VARCHAR(50) NOT NULL,
    channel VARCHAR(50) NOT NULL,
    request_payload JSONB,
    response_payload JSONB,
    status VARCHAR(50) DEFAULT 'PENDING',
    current_state VARCHAR(50),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completed_date TIMESTAMP,
    CONSTRAINT fk_request_flow FOREIGN KEY (flow_code) REFERENCES FLOW(flow_code),
    CONSTRAINT fk_request_operation FOREIGN KEY (operation) REFERENCES OPERATION(operation_code),
    CONSTRAINT fk_request_channel FOREIGN KEY (channel) REFERENCES CHANNEL(channel_code)
);

CREATE INDEX idx_request_party ON REQUEST(party_id);
CREATE INDEX idx_request_status ON REQUEST(status);
CREATE INDEX idx_request_created ON REQUEST(created_date);

-- REQUEST_ITEM Table
CREATE TABLE REQUEST_ITEM (
    request_item_id VARCHAR(50) PRIMARY KEY,
    request_id VARCHAR(50) NOT NULL,
    account_number VARCHAR(50),
    flow_code VARCHAR(50) NOT NULL,
    product_code VARCHAR(50) NOT NULL,
    operation VARCHAR(50) NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    item_payload JSONB,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_request_item_request FOREIGN KEY (request_id) REFERENCES REQUEST(request_id),
    CONSTRAINT fk_request_item_flow FOREIGN KEY (flow_code) REFERENCES FLOW(flow_code),
    CONSTRAINT fk_request_item_product FOREIGN KEY (product_code) REFERENCES PRODUCT(product_code),
    CONSTRAINT fk_request_item_operation FOREIGN KEY (operation) REFERENCES OPERATION(operation_code)
);

-- TRANSACTION_LOG Table
CREATE TABLE TRANSACTION_LOG (
    transaction_log_id SERIAL PRIMARY KEY,
    request_id VARCHAR(50) NOT NULL,
    system_name VARCHAR(200) NOT NULL,
    request_payload JSONB,
    response_payload JSONB,
    status VARCHAR(50),
    error_message TEXT,
    execution_time_ms INT,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transaction_log_request FOREIGN KEY (request_id) REFERENCES REQUEST(request_id)
);

CREATE INDEX idx_transaction_log_request ON TRANSACTION_LOG(request_id);
