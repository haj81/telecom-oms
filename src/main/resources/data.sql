-- Insert Channels
INSERT INTO CHANNEL (channel_code, name) VALUES
('WEB', 'Web Portal'),
('MOBILE', 'Mobile App'),
('API', 'API Gateway'),
('IVR', 'Interactive Voice Response'),
('RETAIL', 'Retail Store'),
('CALLCENTER', 'Call Center'),
('PARTNER', 'Partner Portal'),
('CHATBOT', 'AI Chatbot'),
('SMS', 'SMS Gateway'),
('EMAIL', 'Email Channel');

-- Insert Operations
INSERT INTO OPERATION (operation_code, name, description) VALUES
('NEW', 'New Subscription', 'Create new telecom subscription'),
('MODIFY', 'Modify Service', 'Modify existing service'),
('CANCEL', 'Cancel Service', 'Cancel telecom service'),
('SUSPEND', 'Suspend Service', 'Temporarily suspend service'),
('RESUME', 'Resume Service', 'Resume suspended service'),
('UPGRADE', 'Upgrade Plan', 'Upgrade to higher tier plan'),
('DOWNGRADE', 'Downgrade Plan', 'Downgrade to lower tier plan'),
('PORT_IN', 'Port In', 'Port number from another operator'),
('PORT_OUT', 'Port Out', 'Port number to another operator'),
('RECHARGE', 'Recharge', 'Recharge prepaid account'),
('ACTIVATION', 'Activation', 'Activate new SIM card'),
('SIM_SWAP', 'SIM Swap', 'Replace SIM card');

-- Insert Products
INSERT INTO PRODUCT (product_code, product_desc, crm_product_code, is_active) VALUES
('POSTPAID_BASIC', 'Postpaid Basic Plan - 10GB Data, Unlimited Calls', 'CRM_PP_001', true),
('POSTPAID_PREMIUM', 'Postpaid Premium Plan - 50GB Data, Unlimited Everything', 'CRM_PP_002', true),
('POSTPAID_FAMILY', 'Postpaid Family Plan - 100GB Shared Data', 'CRM_PP_003', true),
('POSTPAID_BUSINESS', 'Business Postpaid - 200GB, Priority Support', 'CRM_PP_004', true),
('PREPAID_STARTER', 'Prepaid Starter Pack - 5GB', 'CRM_PR_001', true),
('PREPAID_POWER', 'Prepaid Power Pack - 20GB', 'CRM_PR_002', true),
('PREPAID_UNLIMITED', 'Prepaid Unlimited - 30 Days Validity', 'CRM_PR_003', true),
('BROADBAND_100', 'Home Broadband 100Mbps', 'CRM_BB_001', true),
('BROADBAND_500', 'Home Broadband 500Mbps', 'CRM_BB_002', true),
('BROADBAND_1000', 'Fiber Broadband 1Gbps', 'CRM_BB_003', true),
('INTL_ROAMING', 'International Roaming Pack - 50 Countries', 'CRM_IR_001', true),
('INTL_ROAMING_PREMIUM', 'Premium Roaming Pack - Worldwide', 'CRM_IR_002', true),
('DATA_BOOSTER_5GB', 'Data Booster 5GB', 'CRM_DB_001', true),
('DATA_BOOSTER_10GB', 'Data Booster 10GB', 'CRM_DB_002', true),
('VOICE_ADDON', 'Voice Add-on 100 Minutes International', 'CRM_VA_001', true),
('SMS_PACK', 'SMS Pack 1000 Messages', 'CRM_SMS_001', true),
('IOT_DEVICE', 'IoT Device Connectivity', 'CRM_IOT_001', true),
('SMARTWATCH', 'Smartwatch Data Plan', 'CRM_SW_001', true);

-- Insert Actions
INSERT INTO ACTION (action_code, action_name, implementation_class_path) VALUES
('VAL_001', 'Validate Customer', 'validateCustomerAction'),
('VAL_002', 'Validate Product', 'validateProductAction'),
('VAL_003', 'Validate Credit', 'validateCreditAction'),
('VAL_004', 'Validate Inventory', 'validateInventoryAction'),
('CRM_001', 'Create CRM Order', 'createCRMOrderAction'),
('CRM_002', 'Update CRM Customer', 'updateCRMCustomerAction'),
('CRM_003', 'Cancel CRM Order', 'cancelCRMOrderAction'),
('BILL_001', 'Create Billing Account', 'createBillingAccountAction'),
('BILL_002', 'Update Billing Profile', 'updateBillingProfileAction'),
('BILL_003', 'Generate Invoice', 'generateInvoiceAction'),
('PROV_001', 'Provision Service', 'provisionServiceAction'),
('PROV_002', 'Activate SIM', 'activateSIMAction'),
('PROV_003', 'Configure Network', 'configureNetworkAction'),
('PROV_004', 'Port Number', 'portNumberAction'),
('INV_001', 'Reserve Inventory', 'reserveInventoryAction'),
('INV_002', 'Allocate SIM', 'allocateSIMAction'),
('NOTIF_001', 'Send Email Notification', 'sendEmailNotificationAction'),
('NOTIF_002', 'Send SMS Notification', 'sendSMSNotificationAction'),
('NOTIF_003', 'Send Push Notification', 'sendPushNotificationAction'),
('PAY_001', 'Process Payment', 'processPaymentAction'),
('PAY_002', 'Refund Payment', 'refundPaymentAction');

-- Insert Process Attributes
INSERT INTO PROCESS_ATTRIBUTE (process_attribute_code, process_code, process_attribute_name) VALUES
('PROC_ATTR_001', 'PROC_001', 'approval_required'),
('PROC_ATTR_002', 'PROC_001', 'credit_check_enabled'),
('PROC_ATTR_003', 'PROC_002', 'auto_provision'),
('PROC_ATTR_004', 'PROC_003', 'notification_channels'),
('PROC_ATTR_005', 'PROC_004', 'max_retry_attempts');

-- Insert Flows
INSERT INTO FLOW (flow_code, product_code, process_code, operation, channel) VALUES
('FLOW_PP_NEW_WEB', 'POSTPAID_BASIC', 'PROC_001', 'NEW', 'WEB'),
('FLOW_PP_NEW_MOBILE', 'POSTPAID_BASIC', 'PROC_001', 'NEW', 'MOBILE'),
('FLOW_PP_NEW_API', 'POSTPAID_BASIC', 'PROC_001', 'NEW', 'API');

-- Insert Flow States (Sample for Postpaid New Web)
INSERT INTO FLOW_STATE (flow_code, state_id, next_state_id, result_code, action_code, sequence_order) VALUES
('FLOW_PP_NEW_WEB', 'START', 'VALIDATE_CUST', 'SUCCESS', 'VAL_001', 1),
('FLOW_PP_NEW_WEB', 'VALIDATE_CUST', 'VALIDATE_CREDIT', 'SUCCESS', 'VAL_003', 2),
('FLOW_PP_NEW_WEB', 'VALIDATE_CUST', 'ERROR', 'FAILED', 'NOTIF_001', 2),
('FLOW_PP_NEW_WEB', 'VALIDATE_CREDIT', 'VALIDATE_PROD', 'SUCCESS', 'VAL_002', 3),
('FLOW_PP_NEW_WEB', 'VALIDATE_CREDIT', 'ERROR', 'FAILED', 'NOTIF_001', 3),
('FLOW_PP_NEW_WEB', 'VALIDATE_PROD', 'RESERVE_INV', 'SUCCESS', 'INV_001', 4),
('FLOW_PP_NEW_WEB', 'RESERVE_INV', 'ALLOCATE_SIM', 'SUCCESS', 'INV_002', 5),
('FLOW_PP_NEW_WEB', 'ALLOCATE_SIM', 'PROCESS_PAYMENT', 'SUCCESS', 'PAY_001', 6),
('FLOW_PP_NEW_WEB', 'PROCESS_PAYMENT', 'CREATE_CRM', 'SUCCESS', 'CRM_001', 7),
('FLOW_PP_NEW_WEB', 'PROCESS_PAYMENT', 'ERROR', 'FAILED', 'NOTIF_001', 7),
('FLOW_PP_NEW_WEB', 'CREATE_CRM', 'CREATE_BILL', 'SUCCESS', 'BILL_001', 8),
('FLOW_PP_NEW_WEB', 'CREATE_BILL', 'PROVISION', 'SUCCESS', 'PROV_001', 9),
('FLOW_PP_NEW_WEB', 'PROVISION', 'ACTIVATE_SIM', 'SUCCESS', 'PROV_002', 10),
('FLOW_PP_NEW_WEB', 'ACTIVATE_SIM', 'NOTIFY_EMAIL', 'SUCCESS', 'NOTIF_001', 11),
('FLOW_PP_NEW_WEB', 'NOTIFY_EMAIL', 'NOTIFY_SMS', 'SUCCESS', 'NOTIF_002', 12),
('FLOW_PP_NEW_WEB', 'NOTIFY_SMS', 'END', 'SUCCESS', 'NOTIF_002', 13);
