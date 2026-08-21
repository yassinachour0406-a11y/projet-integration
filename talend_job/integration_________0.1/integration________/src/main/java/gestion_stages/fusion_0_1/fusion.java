// ============================================================================
//
// Copyright (c) 2006-2015, Talend SA
//
// Ce code source a été automatiquement généré par_Talend Open Studio for Data Integration
// / Soumis à la Licence Apache, Version 2.0 (la "Licence") ;
// votre utilisation de ce fichier doit respecter les termes de la Licence.
// Vous pouvez obtenir une copie de la Licence sur
// http://www.apache.org/licenses/LICENSE-2.0
// 
// Sauf lorsqu'explicitement prévu par la loi en vigueur ou accepté par écrit, le logiciel
// distribué sous la Licence est distribué "TEL QUEL",
// SANS GARANTIE OU CONDITION D'AUCUNE SORTE, expresse ou implicite.
// Consultez la Licence pour connaître la terminologie spécifique régissant les autorisations et
// les limites prévues par la Licence.


package gestion_stages.fusion_0_1;

import routines.Numeric;
import routines.DataOperation;
import routines.TalendDataGenerator;
import routines.TalendStringUtil;
import routines.ProjetStages;
import routines.TalendString;
import routines.StringHandling;
import routines.Relational;
import routines.TalendDate;
import routines.Mathematical;
import routines.system.*;
import routines.system.api.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.Comparator;
 





@SuppressWarnings("unused")

/**
 * Job: fusion Purpose: Fusion SQL des tables staging vers les tables finales.<br>
 * Description: Contient uniquement les tMysqlRow de fusion. Ajouter les tRunJob d import avant et le contrôle après. <br>
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status 
 */
public class fusion implements TalendJob {

protected static void logIgnoredError(String message, Throwable cause) {
       System.err.println(message);
       if (cause != null) {
               cause.printStackTrace();
       }

}


	public final Object obj = new Object();

	// for transmiting parameters purpose
	private Object valueObject = null;

	public Object getValueObject() {
		return this.valueObject;
	}

	public void setValueObject(Object valueObject) {
		this.valueObject = valueObject;
	}
	
	private final static String defaultCharset = java.nio.charset.Charset.defaultCharset().name();

	
	private final static String utf8Charset = "UTF-8";
	//contains type for every context property
	public class PropertiesWithType extends java.util.Properties {
		private static final long serialVersionUID = 1L;
		private java.util.Map<String,String> propertyTypes = new java.util.HashMap<>();
		
		public PropertiesWithType(java.util.Properties properties){
			super(properties);
		}
		public PropertiesWithType(){
			super();
		}
		
		public void setContextType(String key, String type) {
			propertyTypes.put(key,type);
		}
	
		public String getContextType(String key) {
			return propertyTypes.get(key);
		}
	}
	
	// create and load default properties
	private java.util.Properties defaultProps = new java.util.Properties();
	// create application properties with default
	public class ContextProperties extends PropertiesWithType {

		private static final long serialVersionUID = 1L;

		public ContextProperties(java.util.Properties properties){
			super(properties);
		}
		public ContextProperties(){
			super();
		}

		public void synchronizeContext(){
			
			if(annee_academique != null){
				
					this.setProperty("annee_academique", annee_academique.toString());
				
			}
			
			if(nom_source != null){
				
					this.setProperty("nom_source", nom_source.toString());
				
			}
			
			if(mysql_host != null){
				
					this.setProperty("mysql_host", mysql_host.toString());
				
			}
			
			if(mysql_port != null){
				
					this.setProperty("mysql_port", mysql_port.toString());
				
			}
			
			if(mysql_database != null){
				
					this.setProperty("mysql_database", mysql_database.toString());
				
			}
			
			if(mysql_user != null){
				
					this.setProperty("mysql_user", mysql_user.toString());
				
			}
			
			if(mysql_password != null){
				
					this.setProperty("mysql_password", mysql_password.toString());
				
			}
			
			if(fichier_access != null){
				
					this.setProperty("fichier_access", fichier_access.toString());
				
			}
			
		}
		
		//if the stored or passed value is "<TALEND_NULL>" string, it mean null
		public String getStringValue(String key) {
			String origin_value = this.getProperty(key);
			if(NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY.equals(origin_value)) {
				return null;
			}
			return origin_value;
		}

public String annee_academique;
public String getAnnee_academique(){
	return this.annee_academique;
}
public String nom_source;
public String getNom_source(){
	return this.nom_source;
}
public String mysql_host;
public String getMysql_host(){
	return this.mysql_host;
}
public String mysql_port;
public String getMysql_port(){
	return this.mysql_port;
}
public String mysql_database;
public String getMysql_database(){
	return this.mysql_database;
}
public String mysql_user;
public String getMysql_user(){
	return this.mysql_user;
}
public String mysql_password;
public String getMysql_password(){
	return this.mysql_password;
}
public String fichier_access;
public String getFichier_access(){
	return this.fichier_access;
}
	}
	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.
	public ContextProperties getContext() {
		return this.context;
	}
	private final String jobVersion = "0.1";
	private final String jobName = "fusion";
	private final String projectName = "GESTION_STAGES";
	public Integer errorCode = null;
	private String currentComponent = "";
	
		private final java.util.Map<String, Object> globalMap = new java.util.HashMap<String, Object>();
        private final static java.util.Map<String, Object> junitGlobalMap = new java.util.HashMap<String, Object>();
	
		private final java.util.Map<String, Long> start_Hash = new java.util.HashMap<String, Long>();
		private final java.util.Map<String, Long> end_Hash = new java.util.HashMap<String, Long>();
		private final java.util.Map<String, Boolean> ok_Hash = new java.util.HashMap<String, Boolean>();
		public  final java.util.List<String[]> globalBuffer = new java.util.ArrayList<String[]>();
	

private RunStat runStat = new RunStat();

	// OSGi DataSource
	private final static String KEY_DB_DATASOURCES = "KEY_DB_DATASOURCES";
	
	private final static String KEY_DB_DATASOURCES_RAW = "KEY_DB_DATASOURCES_RAW";

	public void setDataSources(java.util.Map<String, javax.sql.DataSource> dataSources) {
		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		for (java.util.Map.Entry<String, javax.sql.DataSource> dataSourceEntry : dataSources.entrySet()) {
			talendDataSources.put(dataSourceEntry.getKey(), new routines.system.TalendDataSource(dataSourceEntry.getValue()));
		}
		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}
	
	public void setDataSourceReferences(List serviceReferences) throws Exception{
		
		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		java.util.Map<String, javax.sql.DataSource> dataSources = new java.util.HashMap<String, javax.sql.DataSource>();
		
		for (java.util.Map.Entry<String, javax.sql.DataSource> entry : BundleUtils.getServices(serviceReferences,  javax.sql.DataSource.class).entrySet()) {
                    dataSources.put(entry.getKey(), entry.getValue());
                    talendDataSources.put(entry.getKey(), new routines.system.TalendDataSource(entry.getValue()));
		}

		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}


private final java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
private final java.io.PrintStream errorMessagePS = new java.io.PrintStream(new java.io.BufferedOutputStream(baos));

public String getExceptionStackTrace() {
	if ("failure".equals(this.getStatus())) {
		errorMessagePS.flush();
		return baos.toString();
	}
	return null;
}

private Exception exception;

public Exception getException() {
	if ("failure".equals(this.getStatus())) {
		return this.exception;
	}
	return null;
}

private class TalendException extends Exception {

	private static final long serialVersionUID = 1L;

	private java.util.Map<String, Object> globalMap = null;
	private Exception e = null;
	private String currentComponent = null;
	private String virtualComponentName = null;
	
	public void setVirtualComponentName (String virtualComponentName){
		this.virtualComponentName = virtualComponentName;
	}

	private TalendException(Exception e, String errorComponent, final java.util.Map<String, Object> globalMap) {
		this.currentComponent= errorComponent;
		this.globalMap = globalMap;
		this.e = e;
	}

	public Exception getException() {
		return this.e;
	}

	public String getCurrentComponent() {
		return this.currentComponent;
	}

	
    public String getExceptionCauseMessage(Exception e){
        Throwable cause = e;
        String message = null;
        int i = 10;
        while (null != cause && 0 < i--) {
            message = cause.getMessage();
            if (null == message) {
                cause = cause.getCause();
            } else {
                break;          
            }
        }
        if (null == message) {
            message = e.getClass().getName();
        }   
        return message;
    }

	@Override
	public void printStackTrace() {
		if (!(e instanceof TalendException || e instanceof TDieException)) {
			if(virtualComponentName!=null && currentComponent.indexOf(virtualComponentName+"_")==0){
				globalMap.put(virtualComponentName+"_ERROR_MESSAGE",getExceptionCauseMessage(e));
			}
			globalMap.put(currentComponent+"_ERROR_MESSAGE",getExceptionCauseMessage(e));
			System.err.println("Exception in component " + currentComponent + " (" + jobName + ")");
		}
		if (!(e instanceof TDieException)) {
			if(e instanceof TalendException){
				e.printStackTrace();
			} else {
				e.printStackTrace();
				e.printStackTrace(errorMessagePS);
				fusion.this.exception = e;
			}
		}
		if (!(e instanceof TalendException)) {
		try {
			for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
				if (m.getName().compareTo(currentComponent + "_error") == 0) {
					m.invoke(fusion.this, new Object[] { e , currentComponent, globalMap});
					break;
				}
			}

			if(!(e instanceof TDieException)){
			}
		} catch (Exception e) {
			this.e.printStackTrace();
		}
		}
	}
}

			public void tRunJob_5_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tRunJob_5_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tRunJob_4_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tRunJob_4_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tRunJob_3_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tRunJob_3_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tRunJob_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tRunJob_1_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tRunJob_2_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tRunJob_2_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlRow_01_FUSION_ETUDIANTS_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlRow_01_FUSION_ETUDIANTS_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlRow_02_ETUDIANT_SOURCE_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlRow_02_ETUDIANT_SOURCE_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlRow_03_FUSION_ENSEIGNANTS_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlRow_03_FUSION_ENSEIGNANTS_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlRow_04_ENSEIGNANT_SOURCE_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlRow_04_ENSEIGNANT_SOURCE_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlRow_05_FUSION_DATES_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlRow_05_FUSION_DATES_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlRow_06_FUSION_STAGES_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlRow_06_FUSION_STAGES_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlRow_07_ETUDIANT_STAGE_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlRow_07_ETUDIANT_STAGE_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tRunJob_6_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tRunJob_6_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tRunJob_5_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tRunJob_4_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tRunJob_3_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tRunJob_1_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tRunJob_2_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlRow_01_FUSION_ETUDIANTS_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlRow_02_ETUDIANT_SOURCE_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlRow_03_FUSION_ENSEIGNANTS_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlRow_04_ENSEIGNANT_SOURCE_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlRow_05_FUSION_DATES_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlRow_06_FUSION_STAGES_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlRow_07_ETUDIANT_STAGE_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tRunJob_6_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
	





public void tRunJob_5Process(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tRunJob_5_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tRunJob_5 begin ] start
	 */

	

	
		
		ok_Hash.put("tRunJob_5", false);
		start_Hash.put("tRunJob_5", System.currentTimeMillis());
		
	
	currentComponent="tRunJob_5";

	
		int tos_count_tRunJob_5 = 0;
		


 



/**
 * [tRunJob_5 begin ] stop
 */
	
	/**
	 * [tRunJob_5 main ] start
	 */

	

	
	
	currentComponent="tRunJob_5";

	
	java.util.List<String> paraList_tRunJob_5 = new java.util.ArrayList<String>();
	
	        				paraList_tRunJob_5.add("--father_pid="+pid);
	      			
	        				paraList_tRunJob_5.add("--root_pid="+rootPid);
	      			
	        				paraList_tRunJob_5.add("--father_node=tRunJob_5");
	      			
	        				paraList_tRunJob_5.add("--context=Default");
	      			
		if(enableLogStash){
			paraList_tRunJob_5.add("--audit.enabled="+enableLogStash);
		}
		
	//for feature:10589
	
		paraList_tRunJob_5.add("--stat_port=" + portStats);
	

	if(resuming_logs_dir_path != null){
		paraList_tRunJob_5.add("--resuming_logs_dir_path=" + resuming_logs_dir_path);
	}
	String childResumePath_tRunJob_5 = ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path);
	String tRunJobName_tRunJob_5 = ResumeUtil.getRighttRunJob(resuming_checkpoint_path);
	if("tRunJob_5".equals(tRunJobName_tRunJob_5) && childResumePath_tRunJob_5 != null){
		paraList_tRunJob_5.add("--resuming_checkpoint_path=" + ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path));
	}
	paraList_tRunJob_5.add("--parent_part_launcher=JOB:" + jobName + "/NODE:tRunJob_5");
	
	java.util.Map<String, Object> parentContextMap_tRunJob_5 = new java.util.HashMap<String, Object>();

	
		
		context.synchronizeContext();
            class ContextProcessor_tRunJob_5 {
                    private void transmitContext_0() {
                    parentContextMap_tRunJob_5.put("annee_academique", context.annee_academique);
                    paraList_tRunJob_5.add("--context_type " + "annee_academique" + "=" + "id_String");
                    parentContextMap_tRunJob_5.put("nom_source", context.nom_source);
                    paraList_tRunJob_5.add("--context_type " + "nom_source" + "=" + "id_String");
                    parentContextMap_tRunJob_5.put("mysql_host", context.mysql_host);
                    paraList_tRunJob_5.add("--context_type " + "mysql_host" + "=" + "id_String");
                    parentContextMap_tRunJob_5.put("mysql_port", context.mysql_port);
                    paraList_tRunJob_5.add("--context_type " + "mysql_port" + "=" + "id_String");
                    parentContextMap_tRunJob_5.put("mysql_database", context.mysql_database);
                    paraList_tRunJob_5.add("--context_type " + "mysql_database" + "=" + "id_String");
                    parentContextMap_tRunJob_5.put("mysql_user", context.mysql_user);
                    paraList_tRunJob_5.add("--context_type " + "mysql_user" + "=" + "id_String");
                    parentContextMap_tRunJob_5.put("mysql_password", context.mysql_password);
                    paraList_tRunJob_5.add("--context_type " + "mysql_password" + "=" + "id_String");
                    parentContextMap_tRunJob_5.put("fichier_access", context.fichier_access);
                    paraList_tRunJob_5.add("--context_type " + "fichier_access" + "=" + "id_String");
                        }
                    public void transmitAllContext() {
                        transmitContext_0();
                    }
            }
            new ContextProcessor_tRunJob_5().transmitAllContext();
		java.util.Enumeration<?> propertyNames_tRunJob_5 = context.propertyNames();
		while (propertyNames_tRunJob_5.hasMoreElements()) {
			String key_tRunJob_5 = (String) propertyNames_tRunJob_5.nextElement();
			Object value_tRunJob_5 = (Object) context.get(key_tRunJob_5);
			if(value_tRunJob_5!=null) {  
				paraList_tRunJob_5.add("--context_param " + key_tRunJob_5 + "=" + value_tRunJob_5);
			} else {
				paraList_tRunJob_5.add("--context_param " + key_tRunJob_5 + "=" + NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY);
			}
			
		}
		

	Object obj_tRunJob_5 = null;

	
	
		gestion_stages.preparer_annee_0_1.preparer_annee childJob_tRunJob_5 = new gestion_stages.preparer_annee_0_1.preparer_annee();
	    // pass DataSources
	    java.util.Map<String, routines.system.TalendDataSource> talendDataSources_tRunJob_5 = (java.util.Map<String, routines.system.TalendDataSource>) globalMap
	            .get(KEY_DB_DATASOURCES);
	    if (null != talendDataSources_tRunJob_5) {
	        java.util.Map<String, javax.sql.DataSource> dataSources_tRunJob_5 = new java.util.HashMap<String, javax.sql.DataSource>();
	        for (java.util.Map.Entry<String, routines.system.TalendDataSource> talendDataSourceEntry_tRunJob_5 : talendDataSources_tRunJob_5
			        .entrySet()) {
	            dataSources_tRunJob_5.put(talendDataSourceEntry_tRunJob_5.getKey(),
	                    talendDataSourceEntry_tRunJob_5.getValue().getRawDataSource());
	        }
	        childJob_tRunJob_5.setDataSources(dataSources_tRunJob_5);
	    }
		  
			childJob_tRunJob_5.parentContextMap = parentContextMap_tRunJob_5;
		  
		
		String[][] childReturn_tRunJob_5 = childJob_tRunJob_5.runJob((String[]) paraList_tRunJob_5.toArray(new String[paraList_tRunJob_5.size()]));
		
            if(childJob_tRunJob_5.getErrorCode() == null){
                globalMap.put("tRunJob_5_CHILD_RETURN_CODE", childJob_tRunJob_5.getStatus() != null && ("failure").equals(childJob_tRunJob_5.getStatus()) ? 1 : 0);
            }else{
                globalMap.put("tRunJob_5_CHILD_RETURN_CODE", childJob_tRunJob_5.getErrorCode());
            }
            if (childJob_tRunJob_5.getExceptionStackTrace() != null) {
                globalMap.put("tRunJob_5_CHILD_EXCEPTION_STACKTRACE", childJob_tRunJob_5.getExceptionStackTrace());
            }
                    errorCode = childJob_tRunJob_5.getErrorCode();
                if (childJob_tRunJob_5.getErrorCode() != null || ("failure").equals(childJob_tRunJob_5.getStatus())) {
                    java.lang.Exception ce_tRunJob_5 = childJob_tRunJob_5.getException();
                    throw new RuntimeException("Child job running failed.\n" + ((ce_tRunJob_5!=null) ? (ce_tRunJob_5.getClass().getName() + ": " + ce_tRunJob_5.getMessage()) : ""));
                }

 


	tos_count_tRunJob_5++;

/**
 * [tRunJob_5 main ] stop
 */
	
	/**
	 * [tRunJob_5 process_data_begin ] start
	 */

	

	
	
	currentComponent="tRunJob_5";

	

 



/**
 * [tRunJob_5 process_data_begin ] stop
 */
	
	/**
	 * [tRunJob_5 process_data_end ] start
	 */

	

	
	
	currentComponent="tRunJob_5";

	

 



/**
 * [tRunJob_5 process_data_end ] stop
 */
	
	/**
	 * [tRunJob_5 end ] start
	 */

	

	
	
	currentComponent="tRunJob_5";

	

 

ok_Hash.put("tRunJob_5", true);
end_Hash.put("tRunJob_5", System.currentTimeMillis());

				if(execStat){   
   	 				runStat.updateStatOnConnection("OnComponentOk1", 0, "ok");
				}
				tRunJob_4Process(globalMap);



/**
 * [tRunJob_5 end ] stop
 */
				}//end the resume

				



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tRunJob_5 finally ] start
	 */

	

	
	
	currentComponent="tRunJob_5";

	

 



/**
 * [tRunJob_5 finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tRunJob_5_SUBPROCESS_STATE", 1);
	}
	

public void tRunJob_4Process(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tRunJob_4_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tRunJob_4 begin ] start
	 */

	

	
		
		ok_Hash.put("tRunJob_4", false);
		start_Hash.put("tRunJob_4", System.currentTimeMillis());
		
	
	currentComponent="tRunJob_4";

	
		int tos_count_tRunJob_4 = 0;
		


 



/**
 * [tRunJob_4 begin ] stop
 */
	
	/**
	 * [tRunJob_4 main ] start
	 */

	

	
	
	currentComponent="tRunJob_4";

	
	java.util.List<String> paraList_tRunJob_4 = new java.util.ArrayList<String>();
	
	        				paraList_tRunJob_4.add("--father_pid="+pid);
	      			
	        				paraList_tRunJob_4.add("--root_pid="+rootPid);
	      			
	        				paraList_tRunJob_4.add("--father_node=tRunJob_4");
	      			
	        				paraList_tRunJob_4.add("--context=Default");
	      			
		if(enableLogStash){
			paraList_tRunJob_4.add("--audit.enabled="+enableLogStash);
		}
		
	//for feature:10589
	
		paraList_tRunJob_4.add("--stat_port=" + portStats);
	

	if(resuming_logs_dir_path != null){
		paraList_tRunJob_4.add("--resuming_logs_dir_path=" + resuming_logs_dir_path);
	}
	String childResumePath_tRunJob_4 = ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path);
	String tRunJobName_tRunJob_4 = ResumeUtil.getRighttRunJob(resuming_checkpoint_path);
	if("tRunJob_4".equals(tRunJobName_tRunJob_4) && childResumePath_tRunJob_4 != null){
		paraList_tRunJob_4.add("--resuming_checkpoint_path=" + ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path));
	}
	paraList_tRunJob_4.add("--parent_part_launcher=JOB:" + jobName + "/NODE:tRunJob_4");
	
	java.util.Map<String, Object> parentContextMap_tRunJob_4 = new java.util.HashMap<String, Object>();

	
		
		context.synchronizeContext();
            class ContextProcessor_tRunJob_4 {
                    private void transmitContext_0() {
                    parentContextMap_tRunJob_4.put("annee_academique", context.annee_academique);
                    paraList_tRunJob_4.add("--context_type " + "annee_academique" + "=" + "id_String");
                    parentContextMap_tRunJob_4.put("nom_source", context.nom_source);
                    paraList_tRunJob_4.add("--context_type " + "nom_source" + "=" + "id_String");
                    parentContextMap_tRunJob_4.put("mysql_host", context.mysql_host);
                    paraList_tRunJob_4.add("--context_type " + "mysql_host" + "=" + "id_String");
                    parentContextMap_tRunJob_4.put("mysql_port", context.mysql_port);
                    paraList_tRunJob_4.add("--context_type " + "mysql_port" + "=" + "id_String");
                    parentContextMap_tRunJob_4.put("mysql_database", context.mysql_database);
                    paraList_tRunJob_4.add("--context_type " + "mysql_database" + "=" + "id_String");
                    parentContextMap_tRunJob_4.put("mysql_user", context.mysql_user);
                    paraList_tRunJob_4.add("--context_type " + "mysql_user" + "=" + "id_String");
                    parentContextMap_tRunJob_4.put("mysql_password", context.mysql_password);
                    paraList_tRunJob_4.add("--context_type " + "mysql_password" + "=" + "id_String");
                    parentContextMap_tRunJob_4.put("fichier_access", context.fichier_access);
                    paraList_tRunJob_4.add("--context_type " + "fichier_access" + "=" + "id_String");
                        }
                    public void transmitAllContext() {
                        transmitContext_0();
                    }
            }
            new ContextProcessor_tRunJob_4().transmitAllContext();
		java.util.Enumeration<?> propertyNames_tRunJob_4 = context.propertyNames();
		while (propertyNames_tRunJob_4.hasMoreElements()) {
			String key_tRunJob_4 = (String) propertyNames_tRunJob_4.nextElement();
			Object value_tRunJob_4 = (Object) context.get(key_tRunJob_4);
			if(value_tRunJob_4!=null) {  
				paraList_tRunJob_4.add("--context_param " + key_tRunJob_4 + "=" + value_tRunJob_4);
			} else {
				paraList_tRunJob_4.add("--context_param " + key_tRunJob_4 + "=" + NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY);
			}
			
		}
		

	Object obj_tRunJob_4 = null;

	
	
		gestion_stages.import_etudiants_0_1.import_etudiants childJob_tRunJob_4 = new gestion_stages.import_etudiants_0_1.import_etudiants();
	    // pass DataSources
	    java.util.Map<String, routines.system.TalendDataSource> talendDataSources_tRunJob_4 = (java.util.Map<String, routines.system.TalendDataSource>) globalMap
	            .get(KEY_DB_DATASOURCES);
	    if (null != talendDataSources_tRunJob_4) {
	        java.util.Map<String, javax.sql.DataSource> dataSources_tRunJob_4 = new java.util.HashMap<String, javax.sql.DataSource>();
	        for (java.util.Map.Entry<String, routines.system.TalendDataSource> talendDataSourceEntry_tRunJob_4 : talendDataSources_tRunJob_4
			        .entrySet()) {
	            dataSources_tRunJob_4.put(talendDataSourceEntry_tRunJob_4.getKey(),
	                    talendDataSourceEntry_tRunJob_4.getValue().getRawDataSource());
	        }
	        childJob_tRunJob_4.setDataSources(dataSources_tRunJob_4);
	    }
		  
			childJob_tRunJob_4.parentContextMap = parentContextMap_tRunJob_4;
		  
		
		String[][] childReturn_tRunJob_4 = childJob_tRunJob_4.runJob((String[]) paraList_tRunJob_4.toArray(new String[paraList_tRunJob_4.size()]));
		
            if(childJob_tRunJob_4.getErrorCode() == null){
                globalMap.put("tRunJob_4_CHILD_RETURN_CODE", childJob_tRunJob_4.getStatus() != null && ("failure").equals(childJob_tRunJob_4.getStatus()) ? 1 : 0);
            }else{
                globalMap.put("tRunJob_4_CHILD_RETURN_CODE", childJob_tRunJob_4.getErrorCode());
            }
            if (childJob_tRunJob_4.getExceptionStackTrace() != null) {
                globalMap.put("tRunJob_4_CHILD_EXCEPTION_STACKTRACE", childJob_tRunJob_4.getExceptionStackTrace());
            }
                    errorCode = childJob_tRunJob_4.getErrorCode();
                if (childJob_tRunJob_4.getErrorCode() != null || ("failure").equals(childJob_tRunJob_4.getStatus())) {
                    java.lang.Exception ce_tRunJob_4 = childJob_tRunJob_4.getException();
                    throw new RuntimeException("Child job running failed.\n" + ((ce_tRunJob_4!=null) ? (ce_tRunJob_4.getClass().getName() + ": " + ce_tRunJob_4.getMessage()) : ""));
                }

 


	tos_count_tRunJob_4++;

/**
 * [tRunJob_4 main ] stop
 */
	
	/**
	 * [tRunJob_4 process_data_begin ] start
	 */

	

	
	
	currentComponent="tRunJob_4";

	

 



/**
 * [tRunJob_4 process_data_begin ] stop
 */
	
	/**
	 * [tRunJob_4 process_data_end ] start
	 */

	

	
	
	currentComponent="tRunJob_4";

	

 



/**
 * [tRunJob_4 process_data_end ] stop
 */
	
	/**
	 * [tRunJob_4 end ] start
	 */

	

	
	
	currentComponent="tRunJob_4";

	

 

ok_Hash.put("tRunJob_4", true);
end_Hash.put("tRunJob_4", System.currentTimeMillis());

				if(execStat){   
   	 				runStat.updateStatOnConnection("OnComponentOk2", 0, "ok");
				}
				tRunJob_3Process(globalMap);



/**
 * [tRunJob_4 end ] stop
 */
				}//end the resume

				



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tRunJob_4 finally ] start
	 */

	

	
	
	currentComponent="tRunJob_4";

	

 



/**
 * [tRunJob_4 finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tRunJob_4_SUBPROCESS_STATE", 1);
	}
	

public void tRunJob_3Process(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tRunJob_3_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tRunJob_3 begin ] start
	 */

	

	
		
		ok_Hash.put("tRunJob_3", false);
		start_Hash.put("tRunJob_3", System.currentTimeMillis());
		
	
	currentComponent="tRunJob_3";

	
		int tos_count_tRunJob_3 = 0;
		


 



/**
 * [tRunJob_3 begin ] stop
 */
	
	/**
	 * [tRunJob_3 main ] start
	 */

	

	
	
	currentComponent="tRunJob_3";

	
	java.util.List<String> paraList_tRunJob_3 = new java.util.ArrayList<String>();
	
	        				paraList_tRunJob_3.add("--father_pid="+pid);
	      			
	        				paraList_tRunJob_3.add("--root_pid="+rootPid);
	      			
	        				paraList_tRunJob_3.add("--father_node=tRunJob_3");
	      			
	        				paraList_tRunJob_3.add("--context=Default");
	      			
		if(enableLogStash){
			paraList_tRunJob_3.add("--audit.enabled="+enableLogStash);
		}
		
	//for feature:10589
	
		paraList_tRunJob_3.add("--stat_port=" + portStats);
	

	if(resuming_logs_dir_path != null){
		paraList_tRunJob_3.add("--resuming_logs_dir_path=" + resuming_logs_dir_path);
	}
	String childResumePath_tRunJob_3 = ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path);
	String tRunJobName_tRunJob_3 = ResumeUtil.getRighttRunJob(resuming_checkpoint_path);
	if("tRunJob_3".equals(tRunJobName_tRunJob_3) && childResumePath_tRunJob_3 != null){
		paraList_tRunJob_3.add("--resuming_checkpoint_path=" + ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path));
	}
	paraList_tRunJob_3.add("--parent_part_launcher=JOB:" + jobName + "/NODE:tRunJob_3");
	
	java.util.Map<String, Object> parentContextMap_tRunJob_3 = new java.util.HashMap<String, Object>();

	
		
		context.synchronizeContext();
            class ContextProcessor_tRunJob_3 {
                    private void transmitContext_0() {
                    parentContextMap_tRunJob_3.put("annee_academique", context.annee_academique);
                    paraList_tRunJob_3.add("--context_type " + "annee_academique" + "=" + "id_String");
                    parentContextMap_tRunJob_3.put("nom_source", context.nom_source);
                    paraList_tRunJob_3.add("--context_type " + "nom_source" + "=" + "id_String");
                    parentContextMap_tRunJob_3.put("mysql_host", context.mysql_host);
                    paraList_tRunJob_3.add("--context_type " + "mysql_host" + "=" + "id_String");
                    parentContextMap_tRunJob_3.put("mysql_port", context.mysql_port);
                    paraList_tRunJob_3.add("--context_type " + "mysql_port" + "=" + "id_String");
                    parentContextMap_tRunJob_3.put("mysql_database", context.mysql_database);
                    paraList_tRunJob_3.add("--context_type " + "mysql_database" + "=" + "id_String");
                    parentContextMap_tRunJob_3.put("mysql_user", context.mysql_user);
                    paraList_tRunJob_3.add("--context_type " + "mysql_user" + "=" + "id_String");
                    parentContextMap_tRunJob_3.put("mysql_password", context.mysql_password);
                    paraList_tRunJob_3.add("--context_type " + "mysql_password" + "=" + "id_String");
                    parentContextMap_tRunJob_3.put("fichier_access", context.fichier_access);
                    paraList_tRunJob_3.add("--context_type " + "fichier_access" + "=" + "id_String");
                        }
                    public void transmitAllContext() {
                        transmitContext_0();
                    }
            }
            new ContextProcessor_tRunJob_3().transmitAllContext();
		java.util.Enumeration<?> propertyNames_tRunJob_3 = context.propertyNames();
		while (propertyNames_tRunJob_3.hasMoreElements()) {
			String key_tRunJob_3 = (String) propertyNames_tRunJob_3.nextElement();
			Object value_tRunJob_3 = (Object) context.get(key_tRunJob_3);
			if(value_tRunJob_3!=null) {  
				paraList_tRunJob_3.add("--context_param " + key_tRunJob_3 + "=" + value_tRunJob_3);
			} else {
				paraList_tRunJob_3.add("--context_param " + key_tRunJob_3 + "=" + NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY);
			}
			
		}
		

	Object obj_tRunJob_3 = null;

	
	
		gestion_stages.importer_enseignats_0_1.importer_enseignats childJob_tRunJob_3 = new gestion_stages.importer_enseignats_0_1.importer_enseignats();
	    // pass DataSources
	    java.util.Map<String, routines.system.TalendDataSource> talendDataSources_tRunJob_3 = (java.util.Map<String, routines.system.TalendDataSource>) globalMap
	            .get(KEY_DB_DATASOURCES);
	    if (null != talendDataSources_tRunJob_3) {
	        java.util.Map<String, javax.sql.DataSource> dataSources_tRunJob_3 = new java.util.HashMap<String, javax.sql.DataSource>();
	        for (java.util.Map.Entry<String, routines.system.TalendDataSource> talendDataSourceEntry_tRunJob_3 : talendDataSources_tRunJob_3
			        .entrySet()) {
	            dataSources_tRunJob_3.put(talendDataSourceEntry_tRunJob_3.getKey(),
	                    talendDataSourceEntry_tRunJob_3.getValue().getRawDataSource());
	        }
	        childJob_tRunJob_3.setDataSources(dataSources_tRunJob_3);
	    }
		  
			childJob_tRunJob_3.parentContextMap = parentContextMap_tRunJob_3;
		  
		
		String[][] childReturn_tRunJob_3 = childJob_tRunJob_3.runJob((String[]) paraList_tRunJob_3.toArray(new String[paraList_tRunJob_3.size()]));
		
            if(childJob_tRunJob_3.getErrorCode() == null){
                globalMap.put("tRunJob_3_CHILD_RETURN_CODE", childJob_tRunJob_3.getStatus() != null && ("failure").equals(childJob_tRunJob_3.getStatus()) ? 1 : 0);
            }else{
                globalMap.put("tRunJob_3_CHILD_RETURN_CODE", childJob_tRunJob_3.getErrorCode());
            }
            if (childJob_tRunJob_3.getExceptionStackTrace() != null) {
                globalMap.put("tRunJob_3_CHILD_EXCEPTION_STACKTRACE", childJob_tRunJob_3.getExceptionStackTrace());
            }
                    errorCode = childJob_tRunJob_3.getErrorCode();
                if (childJob_tRunJob_3.getErrorCode() != null || ("failure").equals(childJob_tRunJob_3.getStatus())) {
                    java.lang.Exception ce_tRunJob_3 = childJob_tRunJob_3.getException();
                    throw new RuntimeException("Child job running failed.\n" + ((ce_tRunJob_3!=null) ? (ce_tRunJob_3.getClass().getName() + ": " + ce_tRunJob_3.getMessage()) : ""));
                }

 


	tos_count_tRunJob_3++;

/**
 * [tRunJob_3 main ] stop
 */
	
	/**
	 * [tRunJob_3 process_data_begin ] start
	 */

	

	
	
	currentComponent="tRunJob_3";

	

 



/**
 * [tRunJob_3 process_data_begin ] stop
 */
	
	/**
	 * [tRunJob_3 process_data_end ] start
	 */

	

	
	
	currentComponent="tRunJob_3";

	

 



/**
 * [tRunJob_3 process_data_end ] stop
 */
	
	/**
	 * [tRunJob_3 end ] start
	 */

	

	
	
	currentComponent="tRunJob_3";

	

 

ok_Hash.put("tRunJob_3", true);
end_Hash.put("tRunJob_3", System.currentTimeMillis());

				if(execStat){   
   	 				runStat.updateStatOnConnection("OnComponentOk3", 0, "ok");
				}
				tRunJob_1Process(globalMap);



/**
 * [tRunJob_3 end ] stop
 */
				}//end the resume

				



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tRunJob_3 finally ] start
	 */

	

	
	
	currentComponent="tRunJob_3";

	

 



/**
 * [tRunJob_3 finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tRunJob_3_SUBPROCESS_STATE", 1);
	}
	

public void tRunJob_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tRunJob_1_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tRunJob_1 begin ] start
	 */

	

	
		
		ok_Hash.put("tRunJob_1", false);
		start_Hash.put("tRunJob_1", System.currentTimeMillis());
		
	
	currentComponent="tRunJob_1";

	
		int tos_count_tRunJob_1 = 0;
		


 



/**
 * [tRunJob_1 begin ] stop
 */
	
	/**
	 * [tRunJob_1 main ] start
	 */

	

	
	
	currentComponent="tRunJob_1";

	
	java.util.List<String> paraList_tRunJob_1 = new java.util.ArrayList<String>();
	
	        				paraList_tRunJob_1.add("--father_pid="+pid);
	      			
	        				paraList_tRunJob_1.add("--root_pid="+rootPid);
	      			
	        				paraList_tRunJob_1.add("--father_node=tRunJob_1");
	      			
	        				paraList_tRunJob_1.add("--context=Default");
	      			
		if(enableLogStash){
			paraList_tRunJob_1.add("--audit.enabled="+enableLogStash);
		}
		
	//for feature:10589
	
		paraList_tRunJob_1.add("--stat_port=" + portStats);
	

	if(resuming_logs_dir_path != null){
		paraList_tRunJob_1.add("--resuming_logs_dir_path=" + resuming_logs_dir_path);
	}
	String childResumePath_tRunJob_1 = ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path);
	String tRunJobName_tRunJob_1 = ResumeUtil.getRighttRunJob(resuming_checkpoint_path);
	if("tRunJob_1".equals(tRunJobName_tRunJob_1) && childResumePath_tRunJob_1 != null){
		paraList_tRunJob_1.add("--resuming_checkpoint_path=" + ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path));
	}
	paraList_tRunJob_1.add("--parent_part_launcher=JOB:" + jobName + "/NODE:tRunJob_1");
	
	java.util.Map<String, Object> parentContextMap_tRunJob_1 = new java.util.HashMap<String, Object>();

	
		
		context.synchronizeContext();
            class ContextProcessor_tRunJob_1 {
                    private void transmitContext_0() {
                    parentContextMap_tRunJob_1.put("annee_academique", context.annee_academique);
                    paraList_tRunJob_1.add("--context_type " + "annee_academique" + "=" + "id_String");
                    parentContextMap_tRunJob_1.put("nom_source", context.nom_source);
                    paraList_tRunJob_1.add("--context_type " + "nom_source" + "=" + "id_String");
                    parentContextMap_tRunJob_1.put("mysql_host", context.mysql_host);
                    paraList_tRunJob_1.add("--context_type " + "mysql_host" + "=" + "id_String");
                    parentContextMap_tRunJob_1.put("mysql_port", context.mysql_port);
                    paraList_tRunJob_1.add("--context_type " + "mysql_port" + "=" + "id_String");
                    parentContextMap_tRunJob_1.put("mysql_database", context.mysql_database);
                    paraList_tRunJob_1.add("--context_type " + "mysql_database" + "=" + "id_String");
                    parentContextMap_tRunJob_1.put("mysql_user", context.mysql_user);
                    paraList_tRunJob_1.add("--context_type " + "mysql_user" + "=" + "id_String");
                    parentContextMap_tRunJob_1.put("mysql_password", context.mysql_password);
                    paraList_tRunJob_1.add("--context_type " + "mysql_password" + "=" + "id_String");
                    parentContextMap_tRunJob_1.put("fichier_access", context.fichier_access);
                    paraList_tRunJob_1.add("--context_type " + "fichier_access" + "=" + "id_String");
                        }
                    public void transmitAllContext() {
                        transmitContext_0();
                    }
            }
            new ContextProcessor_tRunJob_1().transmitAllContext();
		java.util.Enumeration<?> propertyNames_tRunJob_1 = context.propertyNames();
		while (propertyNames_tRunJob_1.hasMoreElements()) {
			String key_tRunJob_1 = (String) propertyNames_tRunJob_1.nextElement();
			Object value_tRunJob_1 = (Object) context.get(key_tRunJob_1);
			if(value_tRunJob_1!=null) {  
				paraList_tRunJob_1.add("--context_param " + key_tRunJob_1 + "=" + value_tRunJob_1);
			} else {
				paraList_tRunJob_1.add("--context_param " + key_tRunJob_1 + "=" + NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY);
			}
			
		}
		

	Object obj_tRunJob_1 = null;

	
	
		gestion_stages.importer_dates_0_1.importer_dates childJob_tRunJob_1 = new gestion_stages.importer_dates_0_1.importer_dates();
	    // pass DataSources
	    java.util.Map<String, routines.system.TalendDataSource> talendDataSources_tRunJob_1 = (java.util.Map<String, routines.system.TalendDataSource>) globalMap
	            .get(KEY_DB_DATASOURCES);
	    if (null != talendDataSources_tRunJob_1) {
	        java.util.Map<String, javax.sql.DataSource> dataSources_tRunJob_1 = new java.util.HashMap<String, javax.sql.DataSource>();
	        for (java.util.Map.Entry<String, routines.system.TalendDataSource> talendDataSourceEntry_tRunJob_1 : talendDataSources_tRunJob_1
			        .entrySet()) {
	            dataSources_tRunJob_1.put(talendDataSourceEntry_tRunJob_1.getKey(),
	                    talendDataSourceEntry_tRunJob_1.getValue().getRawDataSource());
	        }
	        childJob_tRunJob_1.setDataSources(dataSources_tRunJob_1);
	    }
		  
			childJob_tRunJob_1.parentContextMap = parentContextMap_tRunJob_1;
		  
		
		String[][] childReturn_tRunJob_1 = childJob_tRunJob_1.runJob((String[]) paraList_tRunJob_1.toArray(new String[paraList_tRunJob_1.size()]));
		
            if(childJob_tRunJob_1.getErrorCode() == null){
                globalMap.put("tRunJob_1_CHILD_RETURN_CODE", childJob_tRunJob_1.getStatus() != null && ("failure").equals(childJob_tRunJob_1.getStatus()) ? 1 : 0);
            }else{
                globalMap.put("tRunJob_1_CHILD_RETURN_CODE", childJob_tRunJob_1.getErrorCode());
            }
            if (childJob_tRunJob_1.getExceptionStackTrace() != null) {
                globalMap.put("tRunJob_1_CHILD_EXCEPTION_STACKTRACE", childJob_tRunJob_1.getExceptionStackTrace());
            }
                    errorCode = childJob_tRunJob_1.getErrorCode();
                if (childJob_tRunJob_1.getErrorCode() != null || ("failure").equals(childJob_tRunJob_1.getStatus())) {
                    java.lang.Exception ce_tRunJob_1 = childJob_tRunJob_1.getException();
                    throw new RuntimeException("Child job running failed.\n" + ((ce_tRunJob_1!=null) ? (ce_tRunJob_1.getClass().getName() + ": " + ce_tRunJob_1.getMessage()) : ""));
                }

 


	tos_count_tRunJob_1++;

/**
 * [tRunJob_1 main ] stop
 */
	
	/**
	 * [tRunJob_1 process_data_begin ] start
	 */

	

	
	
	currentComponent="tRunJob_1";

	

 



/**
 * [tRunJob_1 process_data_begin ] stop
 */
	
	/**
	 * [tRunJob_1 process_data_end ] start
	 */

	

	
	
	currentComponent="tRunJob_1";

	

 



/**
 * [tRunJob_1 process_data_end ] stop
 */
	
	/**
	 * [tRunJob_1 end ] start
	 */

	

	
	
	currentComponent="tRunJob_1";

	

 

ok_Hash.put("tRunJob_1", true);
end_Hash.put("tRunJob_1", System.currentTimeMillis());

				if(execStat){   
   	 				runStat.updateStatOnConnection("OnComponentOk4", 0, "ok");
				}
				tRunJob_2Process(globalMap);



/**
 * [tRunJob_1 end ] stop
 */
				}//end the resume

				



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tRunJob_1 finally ] start
	 */

	

	
	
	currentComponent="tRunJob_1";

	

 



/**
 * [tRunJob_1 finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tRunJob_1_SUBPROCESS_STATE", 1);
	}
	

public void tRunJob_2Process(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tRunJob_2_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tRunJob_2 begin ] start
	 */

	

	
		
		ok_Hash.put("tRunJob_2", false);
		start_Hash.put("tRunJob_2", System.currentTimeMillis());
		
	
	currentComponent="tRunJob_2";

	
		int tos_count_tRunJob_2 = 0;
		


 



/**
 * [tRunJob_2 begin ] stop
 */
	
	/**
	 * [tRunJob_2 main ] start
	 */

	

	
	
	currentComponent="tRunJob_2";

	
	java.util.List<String> paraList_tRunJob_2 = new java.util.ArrayList<String>();
	
	        				paraList_tRunJob_2.add("--father_pid="+pid);
	      			
	        				paraList_tRunJob_2.add("--root_pid="+rootPid);
	      			
	        				paraList_tRunJob_2.add("--father_node=tRunJob_2");
	      			
	        				paraList_tRunJob_2.add("--context=Default");
	      			
		if(enableLogStash){
			paraList_tRunJob_2.add("--audit.enabled="+enableLogStash);
		}
		
	//for feature:10589
	
		paraList_tRunJob_2.add("--stat_port=" + portStats);
	

	if(resuming_logs_dir_path != null){
		paraList_tRunJob_2.add("--resuming_logs_dir_path=" + resuming_logs_dir_path);
	}
	String childResumePath_tRunJob_2 = ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path);
	String tRunJobName_tRunJob_2 = ResumeUtil.getRighttRunJob(resuming_checkpoint_path);
	if("tRunJob_2".equals(tRunJobName_tRunJob_2) && childResumePath_tRunJob_2 != null){
		paraList_tRunJob_2.add("--resuming_checkpoint_path=" + ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path));
	}
	paraList_tRunJob_2.add("--parent_part_launcher=JOB:" + jobName + "/NODE:tRunJob_2");
	
	java.util.Map<String, Object> parentContextMap_tRunJob_2 = new java.util.HashMap<String, Object>();

	
		
		context.synchronizeContext();
            class ContextProcessor_tRunJob_2 {
                    private void transmitContext_0() {
                    parentContextMap_tRunJob_2.put("annee_academique", context.annee_academique);
                    paraList_tRunJob_2.add("--context_type " + "annee_academique" + "=" + "id_String");
                    parentContextMap_tRunJob_2.put("nom_source", context.nom_source);
                    paraList_tRunJob_2.add("--context_type " + "nom_source" + "=" + "id_String");
                    parentContextMap_tRunJob_2.put("mysql_host", context.mysql_host);
                    paraList_tRunJob_2.add("--context_type " + "mysql_host" + "=" + "id_String");
                    parentContextMap_tRunJob_2.put("mysql_port", context.mysql_port);
                    paraList_tRunJob_2.add("--context_type " + "mysql_port" + "=" + "id_String");
                    parentContextMap_tRunJob_2.put("mysql_database", context.mysql_database);
                    paraList_tRunJob_2.add("--context_type " + "mysql_database" + "=" + "id_String");
                    parentContextMap_tRunJob_2.put("mysql_user", context.mysql_user);
                    paraList_tRunJob_2.add("--context_type " + "mysql_user" + "=" + "id_String");
                    parentContextMap_tRunJob_2.put("mysql_password", context.mysql_password);
                    paraList_tRunJob_2.add("--context_type " + "mysql_password" + "=" + "id_String");
                    parentContextMap_tRunJob_2.put("fichier_access", context.fichier_access);
                    paraList_tRunJob_2.add("--context_type " + "fichier_access" + "=" + "id_String");
                        }
                    public void transmitAllContext() {
                        transmitContext_0();
                    }
            }
            new ContextProcessor_tRunJob_2().transmitAllContext();
		java.util.Enumeration<?> propertyNames_tRunJob_2 = context.propertyNames();
		while (propertyNames_tRunJob_2.hasMoreElements()) {
			String key_tRunJob_2 = (String) propertyNames_tRunJob_2.nextElement();
			Object value_tRunJob_2 = (Object) context.get(key_tRunJob_2);
			if(value_tRunJob_2!=null) {  
				paraList_tRunJob_2.add("--context_param " + key_tRunJob_2 + "=" + value_tRunJob_2);
			} else {
				paraList_tRunJob_2.add("--context_param " + key_tRunJob_2 + "=" + NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY);
			}
			
		}
		

	Object obj_tRunJob_2 = null;

	
	
		gestion_stages.importer_stages_0_1.importer_stages childJob_tRunJob_2 = new gestion_stages.importer_stages_0_1.importer_stages();
	    // pass DataSources
	    java.util.Map<String, routines.system.TalendDataSource> talendDataSources_tRunJob_2 = (java.util.Map<String, routines.system.TalendDataSource>) globalMap
	            .get(KEY_DB_DATASOURCES);
	    if (null != talendDataSources_tRunJob_2) {
	        java.util.Map<String, javax.sql.DataSource> dataSources_tRunJob_2 = new java.util.HashMap<String, javax.sql.DataSource>();
	        for (java.util.Map.Entry<String, routines.system.TalendDataSource> talendDataSourceEntry_tRunJob_2 : talendDataSources_tRunJob_2
			        .entrySet()) {
	            dataSources_tRunJob_2.put(talendDataSourceEntry_tRunJob_2.getKey(),
	                    talendDataSourceEntry_tRunJob_2.getValue().getRawDataSource());
	        }
	        childJob_tRunJob_2.setDataSources(dataSources_tRunJob_2);
	    }
		  
			childJob_tRunJob_2.parentContextMap = parentContextMap_tRunJob_2;
		  
		
		String[][] childReturn_tRunJob_2 = childJob_tRunJob_2.runJob((String[]) paraList_tRunJob_2.toArray(new String[paraList_tRunJob_2.size()]));
		
            if(childJob_tRunJob_2.getErrorCode() == null){
                globalMap.put("tRunJob_2_CHILD_RETURN_CODE", childJob_tRunJob_2.getStatus() != null && ("failure").equals(childJob_tRunJob_2.getStatus()) ? 1 : 0);
            }else{
                globalMap.put("tRunJob_2_CHILD_RETURN_CODE", childJob_tRunJob_2.getErrorCode());
            }
            if (childJob_tRunJob_2.getExceptionStackTrace() != null) {
                globalMap.put("tRunJob_2_CHILD_EXCEPTION_STACKTRACE", childJob_tRunJob_2.getExceptionStackTrace());
            }
                    errorCode = childJob_tRunJob_2.getErrorCode();
                if (childJob_tRunJob_2.getErrorCode() != null || ("failure").equals(childJob_tRunJob_2.getStatus())) {
                    java.lang.Exception ce_tRunJob_2 = childJob_tRunJob_2.getException();
                    throw new RuntimeException("Child job running failed.\n" + ((ce_tRunJob_2!=null) ? (ce_tRunJob_2.getClass().getName() + ": " + ce_tRunJob_2.getMessage()) : ""));
                }

 


	tos_count_tRunJob_2++;

/**
 * [tRunJob_2 main ] stop
 */
	
	/**
	 * [tRunJob_2 process_data_begin ] start
	 */

	

	
	
	currentComponent="tRunJob_2";

	

 



/**
 * [tRunJob_2 process_data_begin ] stop
 */
	
	/**
	 * [tRunJob_2 process_data_end ] start
	 */

	

	
	
	currentComponent="tRunJob_2";

	

 



/**
 * [tRunJob_2 process_data_end ] stop
 */
	
	/**
	 * [tRunJob_2 end ] start
	 */

	

	
	
	currentComponent="tRunJob_2";

	

 

ok_Hash.put("tRunJob_2", true);
end_Hash.put("tRunJob_2", System.currentTimeMillis());

				if(execStat){   
   	 				runStat.updateStatOnConnection("OnComponentOk5", 0, "ok");
				}
				fusionSocietes();
				tMysqlRow_01_FUSION_ETUDIANTSProcess(globalMap);



/**
 * [tRunJob_2 end ] stop
 */
				}//end the resume

				



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tRunJob_2 finally ] start
	 */

	

	
	
	currentComponent="tRunJob_2";

	

 



/**
 * [tRunJob_2 finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tRunJob_2_SUBPROCESS_STATE", 1);
	}

	private void fusionSocietes() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

		String properties = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
		String url = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties;
		String accessUrl = "jdbc:ucanaccess://" + context.fichier_access;

		try (java.sql.Connection accessCnx = java.sql.DriverManager.getConnection(accessUrl);
			 java.sql.Connection cnx = java.sql.DriverManager.getConnection(url, context.mysql_user, context.mysql_password);
			 java.sql.Statement stmt = cnx.createStatement()) {

			if (cnx.getAutoCommit()) {
				cnx.setAutoCommit(false);
			}

			stmt.execute(
				"CREATE TABLE IF NOT EXISTS societe ("
				+ "id_societe BIGINT NOT NULL AUTO_INCREMENT, "
				+ "cle_societe VARCHAR(320) NOT NULL, "
				+ "nom VARCHAR(255) NULL, "
				+ "date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, "
				+ "date_modification TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, "
				+ "PRIMARY KEY (id_societe), "
				+ "UNIQUE KEY uk_societe_cle (cle_societe)"
				+ ")"
			);

			stmt.execute(
				"CREATE TABLE IF NOT EXISTS societe_source ("
				+ "id_societe BIGINT NOT NULL, "
				+ "id_annee INT NOT NULL, "
				+ "societe_id_source VARCHAR(50) NOT NULL, "
				+ "fichier_source VARCHAR(255) NOT NULL, "
				+ "PRIMARY KEY (id_annee, societe_id_source), "
				+ "KEY idx_societe_source_societe (id_societe)"
				+ ")"
			);

			long idAnnee = lireIdAnnee(cnx, context.annee_academique);

			String querySociete = "SELECT * FROM [Societe]";
			try (java.sql.Statement accessStmt = accessCnx.createStatement();
				 java.sql.ResultSet rs = accessStmt.executeQuery(querySociete);
				 java.sql.PreparedStatement upsertSociete = cnx.prepareStatement(
				 	"INSERT INTO societe (cle_societe, nom) VALUES (?, ?) "
				 	+ "ON DUPLICATE KEY UPDATE nom = COALESCE(VALUES(nom), societe.nom)"
				 );
				 java.sql.PreparedStatement selectSociete = cnx.prepareStatement(
				 	"SELECT id_societe FROM societe WHERE cle_societe = ?"
				 );
				 java.sql.PreparedStatement insertSocieteSource = cnx.prepareStatement(
				 	"INSERT IGNORE INTO societe_source (id_societe, id_annee, societe_id_source, fichier_source) VALUES (?, ?, ?, ?)"
				 )) {

				while (rs.next()) {
					String codeSource = lireTexte(rs, "soc_ID", "societe_id", "id_societe", "code_societe");
					String nomSociete = lireTexte(rs, "soc_nom", "nom", "societe", "raison_sociale");

					String cleSociete = normaliserCleSociete(nomSociete, codeSource);
					if (cleSociete == null) {
						continue;
					}

					upsertSociete.setString(1, cleSociete);
					upsertSociete.setString(2, nomSociete);
					upsertSociete.executeUpdate();

					selectSociete.setString(1, cleSociete);
					Long idSociete = null;
					try (java.sql.ResultSet rsSociete = selectSociete.executeQuery()) {
						if (rsSociete.next()) {
							idSociete = rsSociete.getLong(1);
						}
					}

					if (idSociete == null || codeSource == null || codeSource.trim().isEmpty()) {
						continue;
					}

					insertSocieteSource.setLong(1, idSociete);
					insertSocieteSource.setLong(2, idAnnee);
					insertSocieteSource.setString(3, codeSource.trim());
					insertSocieteSource.setString(4, context.nom_source);
					insertSocieteSource.executeUpdate();
				}
			}


			cnx.commit();
		}
	}

	private String lireTexte(java.sql.ResultSet rs, String... colonnes) throws java.sql.SQLException {
		for (String colonne : colonnes) {
			try {
				String valeur = rs.getString(colonne);
				if (valeur != null && !valeur.trim().isEmpty()) {
					return valeur.trim();
				}
			} catch (java.sql.SQLException e) {
				// Colonne absente dans cette base Access, on essaie la suivante.
			}
		}
		return null;
	}

	private String normaliserCleSociete(String nomSociete, String codeSource) {
		if (nomSociete != null && !nomSociete.trim().isEmpty()) {
			return nomSociete.trim().toLowerCase();
		}
		if (codeSource != null && !codeSource.trim().isEmpty()) {
			return "id_" + codeSource.trim();
		}
		return null;
	}

	private long lireIdAnnee(java.sql.Connection cnx, String libelle) throws java.sql.SQLException {
		try (java.sql.PreparedStatement ps = cnx.prepareStatement(
				"SELECT id_annee FROM annee_academique WHERE libelle = ?")) {
			ps.setString(1, libelle);
			try (java.sql.ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return rs.getLong(1);
				}
			}
		}
		throw new RuntimeException("Année académique introuvable : " + libelle);
	}
	

public void tMysqlRow_01_FUSION_ETUDIANTSProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlRow_01_FUSION_ETUDIANTS_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tMysqlRow_01_FUSION_ETUDIANTS begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlRow_01_FUSION_ETUDIANTS", false);
		start_Hash.put("tMysqlRow_01_FUSION_ETUDIANTS", System.currentTimeMillis());
		
	
	currentComponent="tMysqlRow_01_FUSION_ETUDIANTS";

	
		int tos_count_tMysqlRow_01_FUSION_ETUDIANTS = 0;
		

	java.sql.Connection conn_tMysqlRow_01_FUSION_ETUDIANTS = null;
	String query_tMysqlRow_01_FUSION_ETUDIANTS = "";
	boolean whetherReject_tMysqlRow_01_FUSION_ETUDIANTS = false;
			String driverClass_tMysqlRow_01_FUSION_ETUDIANTS = "com.mysql.cj.jdbc.Driver";
		    java.lang.Class jdbcclazz_tMysqlRow_01_FUSION_ETUDIANTS = java.lang.Class.forName(driverClass_tMysqlRow_01_FUSION_ETUDIANTS);
		
        String properties_tMysqlRow_01_FUSION_ETUDIANTS = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
        if (properties_tMysqlRow_01_FUSION_ETUDIANTS == null || properties_tMysqlRow_01_FUSION_ETUDIANTS.trim().length() == 0) {
            properties_tMysqlRow_01_FUSION_ETUDIANTS = "allowLoadLocalInfile=true";
        }else {
            if (!properties_tMysqlRow_01_FUSION_ETUDIANTS.contains("allowLoadLocalInfile=")) {
                properties_tMysqlRow_01_FUSION_ETUDIANTS += "&allowLoadLocalInfile=true";
            }
        }

        String url_tMysqlRow_01_FUSION_ETUDIANTS = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties_tMysqlRow_01_FUSION_ETUDIANTS;
					String dbUser_tMysqlRow_01_FUSION_ETUDIANTS = context.mysql_user;
	        
            		
            		
            		
	final String decryptedPassword_tMysqlRow_01_FUSION_ETUDIANTS = context.mysql_password; 
        		   	
        	        String dbPwd_tMysqlRow_01_FUSION_ETUDIANTS = decryptedPassword_tMysqlRow_01_FUSION_ETUDIANTS;
	        
					
			conn_tMysqlRow_01_FUSION_ETUDIANTS = java.sql.DriverManager.getConnection(url_tMysqlRow_01_FUSION_ETUDIANTS,dbUser_tMysqlRow_01_FUSION_ETUDIANTS,dbPwd_tMysqlRow_01_FUSION_ETUDIANTS);
		
        resourceMap.put("conn_tMysqlRow_01_FUSION_ETUDIANTS", conn_tMysqlRow_01_FUSION_ETUDIANTS);
					if(conn_tMysqlRow_01_FUSION_ETUDIANTS.getAutoCommit()) {
						
				conn_tMysqlRow_01_FUSION_ETUDIANTS.setAutoCommit(false);
			
					}        
					int commitEvery_tMysqlRow_01_FUSION_ETUDIANTS = 10000;
					int commitCounter_tMysqlRow_01_FUSION_ETUDIANTS = 0;
				
        java.sql.Statement stmt_tMysqlRow_01_FUSION_ETUDIANTS = conn_tMysqlRow_01_FUSION_ETUDIANTS.createStatement();
        resourceMap.put("stmt_tMysqlRow_01_FUSION_ETUDIANTS", stmt_tMysqlRow_01_FUSION_ETUDIANTS);

 



/**
 * [tMysqlRow_01_FUSION_ETUDIANTS begin ] stop
 */
	
	/**
	 * [tMysqlRow_01_FUSION_ETUDIANTS main ] start
	 */

	

	
	
	currentComponent="tMysqlRow_01_FUSION_ETUDIANTS";

	

query_tMysqlRow_01_FUSION_ETUDIANTS = "INSERT INTO etudiant (identifiant, nom, prenom) "
+ "SELECT "
+ "TRIM(s.identifiant), "
+ "MAX(NULLIF(TRIM(s.nom), '')), "
+ "MAX(NULLIF(TRIM(s.prenom), '')) "
+ "FROM stg_manuel_etudiant s "
+ "WHERE s.annee_libelle = '" + context.annee_academique + "' "
+ "AND s.fichier_source = '" + context.nom_source + "' "
+ "AND s.identifiant IS NOT NULL "
+ "AND TRIM(s.identifiant) <> '' "
+ "GROUP BY TRIM(s.identifiant) "
+ "ON DUPLICATE KEY UPDATE "
+ "nom = COALESCE(VALUES(nom), etudiant.nom), "
+ "prenom = COALESCE(VALUES(prenom), etudiant.prenom)";
whetherReject_tMysqlRow_01_FUSION_ETUDIANTS = false;
globalMap.put("tMysqlRow_01_FUSION_ETUDIANTS_QUERY",query_tMysqlRow_01_FUSION_ETUDIANTS);
try {
		stmt_tMysqlRow_01_FUSION_ETUDIANTS.execute(query_tMysqlRow_01_FUSION_ETUDIANTS);
		
	} catch (java.lang.Exception e) {
		whetherReject_tMysqlRow_01_FUSION_ETUDIANTS = true;
		
			throw(e);
			
	}
	
	if(!whetherReject_tMysqlRow_01_FUSION_ETUDIANTS) {
		
	}
	
		commitCounter_tMysqlRow_01_FUSION_ETUDIANTS++;
		if(commitEvery_tMysqlRow_01_FUSION_ETUDIANTS <= commitCounter_tMysqlRow_01_FUSION_ETUDIANTS) {
			
			conn_tMysqlRow_01_FUSION_ETUDIANTS.commit();
			
			commitCounter_tMysqlRow_01_FUSION_ETUDIANTS=0;
		}
		

 


	tos_count_tMysqlRow_01_FUSION_ETUDIANTS++;

/**
 * [tMysqlRow_01_FUSION_ETUDIANTS main ] stop
 */
	
	/**
	 * [tMysqlRow_01_FUSION_ETUDIANTS process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlRow_01_FUSION_ETUDIANTS";

	

 



/**
 * [tMysqlRow_01_FUSION_ETUDIANTS process_data_begin ] stop
 */
	
	/**
	 * [tMysqlRow_01_FUSION_ETUDIANTS process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_01_FUSION_ETUDIANTS";

	

 



/**
 * [tMysqlRow_01_FUSION_ETUDIANTS process_data_end ] stop
 */
	
	/**
	 * [tMysqlRow_01_FUSION_ETUDIANTS end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_01_FUSION_ETUDIANTS";

	

	
        stmt_tMysqlRow_01_FUSION_ETUDIANTS.close();
        resourceMap.remove("stmt_tMysqlRow_01_FUSION_ETUDIANTS");
    resourceMap.put("statementClosed_tMysqlRow_01_FUSION_ETUDIANTS", true);
		if(commitEvery_tMysqlRow_01_FUSION_ETUDIANTS>commitCounter_tMysqlRow_01_FUSION_ETUDIANTS){

			
			conn_tMysqlRow_01_FUSION_ETUDIANTS.commit();
			
	
			commitCounter_tMysqlRow_01_FUSION_ETUDIANTS=0;
	
		}
			conn_tMysqlRow_01_FUSION_ETUDIANTS.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
    resourceMap.put("finish_tMysqlRow_01_FUSION_ETUDIANTS", true);
 

ok_Hash.put("tMysqlRow_01_FUSION_ETUDIANTS", true);
end_Hash.put("tMysqlRow_01_FUSION_ETUDIANTS", System.currentTimeMillis());




/**
 * [tMysqlRow_01_FUSION_ETUDIANTS end ] stop
 */
				}//end the resume

				
				    			if(resumeEntryMethodName == null || globalResumeTicket){
				    				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tMysqlRow_01_FUSION_ETUDIANTS:OnSubjobOk", "", Thread.currentThread().getId() + "", "", "", "", "", "");
								}	    				    			
					    	
								if(execStat){    	
									runStat.updateStatOnConnection("OnSubjobOk1", 0, "ok");
								} 
							
							tMysqlRow_02_ETUDIANT_SOURCEProcess(globalMap); 
						



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tMysqlRow_01_FUSION_ETUDIANTS finally ] start
	 */

	

	
	
	currentComponent="tMysqlRow_01_FUSION_ETUDIANTS";

	

try {
    if (resourceMap.get("statementClosed_tMysqlRow_01_FUSION_ETUDIANTS") == null) {
            java.sql.Statement stmtToClose_tMysqlRow_01_FUSION_ETUDIANTS = null;
            if ((stmtToClose_tMysqlRow_01_FUSION_ETUDIANTS = (java.sql.Statement) resourceMap.remove("stmt_tMysqlRow_01_FUSION_ETUDIANTS")) != null) {
                stmtToClose_tMysqlRow_01_FUSION_ETUDIANTS.close();
            }
    }
} finally {
        if(resourceMap.get("finish_tMysqlRow_01_FUSION_ETUDIANTS") == null){
            java.sql.Connection ctn_tMysqlRow_01_FUSION_ETUDIANTS = null;
            if((ctn_tMysqlRow_01_FUSION_ETUDIANTS = (java.sql.Connection)resourceMap.get("conn_tMysqlRow_01_FUSION_ETUDIANTS")) != null){
                try {
                    ctn_tMysqlRow_01_FUSION_ETUDIANTS.close();
                } catch (java.sql.SQLException sqlEx_tMysqlRow_01_FUSION_ETUDIANTS) {
                    String errorMessage_tMysqlRow_01_FUSION_ETUDIANTS = "failed to close the connection in tMysqlRow_01_FUSION_ETUDIANTS :" + sqlEx_tMysqlRow_01_FUSION_ETUDIANTS.getMessage();
                    System.err.println(errorMessage_tMysqlRow_01_FUSION_ETUDIANTS);
                }
            }
        }
    }
 



/**
 * [tMysqlRow_01_FUSION_ETUDIANTS finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlRow_01_FUSION_ETUDIANTS_SUBPROCESS_STATE", 1);
	}
	

public void tMysqlRow_02_ETUDIANT_SOURCEProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlRow_02_ETUDIANT_SOURCE_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tMysqlRow_02_ETUDIANT_SOURCE begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlRow_02_ETUDIANT_SOURCE", false);
		start_Hash.put("tMysqlRow_02_ETUDIANT_SOURCE", System.currentTimeMillis());
		
	
	currentComponent="tMysqlRow_02_ETUDIANT_SOURCE";

	
		int tos_count_tMysqlRow_02_ETUDIANT_SOURCE = 0;
		

	java.sql.Connection conn_tMysqlRow_02_ETUDIANT_SOURCE = null;
	String query_tMysqlRow_02_ETUDIANT_SOURCE = "";
	boolean whetherReject_tMysqlRow_02_ETUDIANT_SOURCE = false;
			String driverClass_tMysqlRow_02_ETUDIANT_SOURCE = "com.mysql.cj.jdbc.Driver";
		    java.lang.Class jdbcclazz_tMysqlRow_02_ETUDIANT_SOURCE = java.lang.Class.forName(driverClass_tMysqlRow_02_ETUDIANT_SOURCE);
		
        String properties_tMysqlRow_02_ETUDIANT_SOURCE = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
        if (properties_tMysqlRow_02_ETUDIANT_SOURCE == null || properties_tMysqlRow_02_ETUDIANT_SOURCE.trim().length() == 0) {
            properties_tMysqlRow_02_ETUDIANT_SOURCE = "allowLoadLocalInfile=true";
        }else {
            if (!properties_tMysqlRow_02_ETUDIANT_SOURCE.contains("allowLoadLocalInfile=")) {
                properties_tMysqlRow_02_ETUDIANT_SOURCE += "&allowLoadLocalInfile=true";
            }
        }

        String url_tMysqlRow_02_ETUDIANT_SOURCE = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties_tMysqlRow_02_ETUDIANT_SOURCE;
					String dbUser_tMysqlRow_02_ETUDIANT_SOURCE = context.mysql_user;
	        
            		
            		
            		
	final String decryptedPassword_tMysqlRow_02_ETUDIANT_SOURCE = context.mysql_password; 
        		   	
        	        String dbPwd_tMysqlRow_02_ETUDIANT_SOURCE = decryptedPassword_tMysqlRow_02_ETUDIANT_SOURCE;
	        
					
			conn_tMysqlRow_02_ETUDIANT_SOURCE = java.sql.DriverManager.getConnection(url_tMysqlRow_02_ETUDIANT_SOURCE,dbUser_tMysqlRow_02_ETUDIANT_SOURCE,dbPwd_tMysqlRow_02_ETUDIANT_SOURCE);
		
        resourceMap.put("conn_tMysqlRow_02_ETUDIANT_SOURCE", conn_tMysqlRow_02_ETUDIANT_SOURCE);
					if(conn_tMysqlRow_02_ETUDIANT_SOURCE.getAutoCommit()) {
						
				conn_tMysqlRow_02_ETUDIANT_SOURCE.setAutoCommit(false);
			
					}        
					int commitEvery_tMysqlRow_02_ETUDIANT_SOURCE = 10000;
					int commitCounter_tMysqlRow_02_ETUDIANT_SOURCE = 0;
				
        java.sql.Statement stmt_tMysqlRow_02_ETUDIANT_SOURCE = conn_tMysqlRow_02_ETUDIANT_SOURCE.createStatement();
        resourceMap.put("stmt_tMysqlRow_02_ETUDIANT_SOURCE", stmt_tMysqlRow_02_ETUDIANT_SOURCE);

 



/**
 * [tMysqlRow_02_ETUDIANT_SOURCE begin ] stop
 */
	
	/**
	 * [tMysqlRow_02_ETUDIANT_SOURCE main ] start
	 */

	

	
	
	currentComponent="tMysqlRow_02_ETUDIANT_SOURCE";

	

query_tMysqlRow_02_ETUDIANT_SOURCE = "INSERT IGNORE INTO etudiant_source "
+ "(id_etudiant, id_annee, identifiant_source, fichier_source) "
+ "SELECT DISTINCT "
+ "e.id_etudiant, "
+ "a.id_annee, "
+ "TRIM(s.identifiant), "
+ "s.fichier_source "
+ "FROM stg_manuel_etudiant s "
+ "JOIN etudiant e "
+ "ON e.identifiant = TRIM(s.identifiant) "
+ "JOIN annee_academique a "
+ "ON a.libelle = s.annee_libelle "
+ "WHERE s.annee_libelle = '" + context.annee_academique + "' "
+ "AND s.fichier_source = '" + context.nom_source + "' "
+ "AND s.identifiant IS NOT NULL "
+ "AND TRIM(s.identifiant) <> ''";
whetherReject_tMysqlRow_02_ETUDIANT_SOURCE = false;
globalMap.put("tMysqlRow_02_ETUDIANT_SOURCE_QUERY",query_tMysqlRow_02_ETUDIANT_SOURCE);
try {
		stmt_tMysqlRow_02_ETUDIANT_SOURCE.execute(query_tMysqlRow_02_ETUDIANT_SOURCE);
		
	} catch (java.lang.Exception e) {
		whetherReject_tMysqlRow_02_ETUDIANT_SOURCE = true;
		
			throw(e);
			
	}
	
	if(!whetherReject_tMysqlRow_02_ETUDIANT_SOURCE) {
		
	}
	
		commitCounter_tMysqlRow_02_ETUDIANT_SOURCE++;
		if(commitEvery_tMysqlRow_02_ETUDIANT_SOURCE <= commitCounter_tMysqlRow_02_ETUDIANT_SOURCE) {
			
			conn_tMysqlRow_02_ETUDIANT_SOURCE.commit();
			
			commitCounter_tMysqlRow_02_ETUDIANT_SOURCE=0;
		}
		

 


	tos_count_tMysqlRow_02_ETUDIANT_SOURCE++;

/**
 * [tMysqlRow_02_ETUDIANT_SOURCE main ] stop
 */
	
	/**
	 * [tMysqlRow_02_ETUDIANT_SOURCE process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlRow_02_ETUDIANT_SOURCE";

	

 



/**
 * [tMysqlRow_02_ETUDIANT_SOURCE process_data_begin ] stop
 */
	
	/**
	 * [tMysqlRow_02_ETUDIANT_SOURCE process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_02_ETUDIANT_SOURCE";

	

 



/**
 * [tMysqlRow_02_ETUDIANT_SOURCE process_data_end ] stop
 */
	
	/**
	 * [tMysqlRow_02_ETUDIANT_SOURCE end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_02_ETUDIANT_SOURCE";

	

	
        stmt_tMysqlRow_02_ETUDIANT_SOURCE.close();
        resourceMap.remove("stmt_tMysqlRow_02_ETUDIANT_SOURCE");
    resourceMap.put("statementClosed_tMysqlRow_02_ETUDIANT_SOURCE", true);
		if(commitEvery_tMysqlRow_02_ETUDIANT_SOURCE>commitCounter_tMysqlRow_02_ETUDIANT_SOURCE){

			
			conn_tMysqlRow_02_ETUDIANT_SOURCE.commit();
			
	
			commitCounter_tMysqlRow_02_ETUDIANT_SOURCE=0;
	
		}
			conn_tMysqlRow_02_ETUDIANT_SOURCE.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
    resourceMap.put("finish_tMysqlRow_02_ETUDIANT_SOURCE", true);
 

ok_Hash.put("tMysqlRow_02_ETUDIANT_SOURCE", true);
end_Hash.put("tMysqlRow_02_ETUDIANT_SOURCE", System.currentTimeMillis());




/**
 * [tMysqlRow_02_ETUDIANT_SOURCE end ] stop
 */
				}//end the resume

				
				    			if(resumeEntryMethodName == null || globalResumeTicket){
				    				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tMysqlRow_02_ETUDIANT_SOURCE:OnSubjobOk", "", Thread.currentThread().getId() + "", "", "", "", "", "");
								}	    				    			
					    	
								if(execStat){    	
									runStat.updateStatOnConnection("OnSubjobOk2", 0, "ok");
								} 
							
							tMysqlRow_03_FUSION_ENSEIGNANTSProcess(globalMap); 
						



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tMysqlRow_02_ETUDIANT_SOURCE finally ] start
	 */

	

	
	
	currentComponent="tMysqlRow_02_ETUDIANT_SOURCE";

	

try {
    if (resourceMap.get("statementClosed_tMysqlRow_02_ETUDIANT_SOURCE") == null) {
            java.sql.Statement stmtToClose_tMysqlRow_02_ETUDIANT_SOURCE = null;
            if ((stmtToClose_tMysqlRow_02_ETUDIANT_SOURCE = (java.sql.Statement) resourceMap.remove("stmt_tMysqlRow_02_ETUDIANT_SOURCE")) != null) {
                stmtToClose_tMysqlRow_02_ETUDIANT_SOURCE.close();
            }
    }
} finally {
        if(resourceMap.get("finish_tMysqlRow_02_ETUDIANT_SOURCE") == null){
            java.sql.Connection ctn_tMysqlRow_02_ETUDIANT_SOURCE = null;
            if((ctn_tMysqlRow_02_ETUDIANT_SOURCE = (java.sql.Connection)resourceMap.get("conn_tMysqlRow_02_ETUDIANT_SOURCE")) != null){
                try {
                    ctn_tMysqlRow_02_ETUDIANT_SOURCE.close();
                } catch (java.sql.SQLException sqlEx_tMysqlRow_02_ETUDIANT_SOURCE) {
                    String errorMessage_tMysqlRow_02_ETUDIANT_SOURCE = "failed to close the connection in tMysqlRow_02_ETUDIANT_SOURCE :" + sqlEx_tMysqlRow_02_ETUDIANT_SOURCE.getMessage();
                    System.err.println(errorMessage_tMysqlRow_02_ETUDIANT_SOURCE);
                }
            }
        }
    }
 



/**
 * [tMysqlRow_02_ETUDIANT_SOURCE finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlRow_02_ETUDIANT_SOURCE_SUBPROCESS_STATE", 1);
	}
	

public void tMysqlRow_03_FUSION_ENSEIGNANTSProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlRow_03_FUSION_ENSEIGNANTS_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tMysqlRow_03_FUSION_ENSEIGNANTS begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlRow_03_FUSION_ENSEIGNANTS", false);
		start_Hash.put("tMysqlRow_03_FUSION_ENSEIGNANTS", System.currentTimeMillis());
		
	
	currentComponent="tMysqlRow_03_FUSION_ENSEIGNANTS";

	
		int tos_count_tMysqlRow_03_FUSION_ENSEIGNANTS = 0;
		

	java.sql.Connection conn_tMysqlRow_03_FUSION_ENSEIGNANTS = null;
	String query_tMysqlRow_03_FUSION_ENSEIGNANTS = "";
	boolean whetherReject_tMysqlRow_03_FUSION_ENSEIGNANTS = false;
			String driverClass_tMysqlRow_03_FUSION_ENSEIGNANTS = "com.mysql.cj.jdbc.Driver";
		    java.lang.Class jdbcclazz_tMysqlRow_03_FUSION_ENSEIGNANTS = java.lang.Class.forName(driverClass_tMysqlRow_03_FUSION_ENSEIGNANTS);
		
        String properties_tMysqlRow_03_FUSION_ENSEIGNANTS = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
        if (properties_tMysqlRow_03_FUSION_ENSEIGNANTS == null || properties_tMysqlRow_03_FUSION_ENSEIGNANTS.trim().length() == 0) {
            properties_tMysqlRow_03_FUSION_ENSEIGNANTS = "allowLoadLocalInfile=true";
        }else {
            if (!properties_tMysqlRow_03_FUSION_ENSEIGNANTS.contains("allowLoadLocalInfile=")) {
                properties_tMysqlRow_03_FUSION_ENSEIGNANTS += "&allowLoadLocalInfile=true";
            }
        }

        String url_tMysqlRow_03_FUSION_ENSEIGNANTS = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties_tMysqlRow_03_FUSION_ENSEIGNANTS;
					String dbUser_tMysqlRow_03_FUSION_ENSEIGNANTS = context.mysql_user;
	        
            		
            		
            		
	final String decryptedPassword_tMysqlRow_03_FUSION_ENSEIGNANTS = context.mysql_password; 
        		   	
        	        String dbPwd_tMysqlRow_03_FUSION_ENSEIGNANTS = decryptedPassword_tMysqlRow_03_FUSION_ENSEIGNANTS;
	        
					
			conn_tMysqlRow_03_FUSION_ENSEIGNANTS = java.sql.DriverManager.getConnection(url_tMysqlRow_03_FUSION_ENSEIGNANTS,dbUser_tMysqlRow_03_FUSION_ENSEIGNANTS,dbPwd_tMysqlRow_03_FUSION_ENSEIGNANTS);
		
        resourceMap.put("conn_tMysqlRow_03_FUSION_ENSEIGNANTS", conn_tMysqlRow_03_FUSION_ENSEIGNANTS);
					if(conn_tMysqlRow_03_FUSION_ENSEIGNANTS.getAutoCommit()) {
						
				conn_tMysqlRow_03_FUSION_ENSEIGNANTS.setAutoCommit(false);
			
					}        
					int commitEvery_tMysqlRow_03_FUSION_ENSEIGNANTS = 10000;
					int commitCounter_tMysqlRow_03_FUSION_ENSEIGNANTS = 0;
				
        java.sql.Statement stmt_tMysqlRow_03_FUSION_ENSEIGNANTS = conn_tMysqlRow_03_FUSION_ENSEIGNANTS.createStatement();
        resourceMap.put("stmt_tMysqlRow_03_FUSION_ENSEIGNANTS", stmt_tMysqlRow_03_FUSION_ENSEIGNANTS);

 



/**
 * [tMysqlRow_03_FUSION_ENSEIGNANTS begin ] stop
 */
	
	/**
	 * [tMysqlRow_03_FUSION_ENSEIGNANTS main ] start
	 */

	

	
	
	currentComponent="tMysqlRow_03_FUSION_ENSEIGNANTS";

	

query_tMysqlRow_03_FUSION_ENSEIGNANTS = "INSERT INTO enseignant (cle_enseignant, nom, prenom, email) "
+ "SELECT "
+ "TRIM(s.cle_enseignant), "
+ "MAX(NULLIF(TRIM(s.nom), '')), "
+ "MAX(NULLIF(TRIM(s.prenom), '')), "
+ "MAX(NULLIF(TRIM(s.email), '')) "
+ "FROM stg_manuel_enseignant s "
+ "WHERE s.annee_libelle = '" + context.annee_academique + "' "
+ "AND s.fichier_source = '" + context.nom_source + "' "
+ "AND s.cle_enseignant IS NOT NULL "
+ "AND TRIM(s.cle_enseignant) <> '' "
+ "GROUP BY TRIM(s.cle_enseignant) "
+ "ON DUPLICATE KEY UPDATE "
+ "nom = COALESCE(VALUES(nom), enseignant.nom), "
+ "prenom = COALESCE(VALUES(prenom), enseignant.prenom), "
+ "email = COALESCE(VALUES(email), enseignant.email)";
whetherReject_tMysqlRow_03_FUSION_ENSEIGNANTS = false;
globalMap.put("tMysqlRow_03_FUSION_ENSEIGNANTS_QUERY",query_tMysqlRow_03_FUSION_ENSEIGNANTS);
try {
		stmt_tMysqlRow_03_FUSION_ENSEIGNANTS.execute(query_tMysqlRow_03_FUSION_ENSEIGNANTS);
		
	} catch (java.lang.Exception e) {
		whetherReject_tMysqlRow_03_FUSION_ENSEIGNANTS = true;
		
			throw(e);
			
	}
	
	if(!whetherReject_tMysqlRow_03_FUSION_ENSEIGNANTS) {
		
	}
	
		commitCounter_tMysqlRow_03_FUSION_ENSEIGNANTS++;
		if(commitEvery_tMysqlRow_03_FUSION_ENSEIGNANTS <= commitCounter_tMysqlRow_03_FUSION_ENSEIGNANTS) {
			
			conn_tMysqlRow_03_FUSION_ENSEIGNANTS.commit();
			
			commitCounter_tMysqlRow_03_FUSION_ENSEIGNANTS=0;
		}
		

 


	tos_count_tMysqlRow_03_FUSION_ENSEIGNANTS++;

/**
 * [tMysqlRow_03_FUSION_ENSEIGNANTS main ] stop
 */
	
	/**
	 * [tMysqlRow_03_FUSION_ENSEIGNANTS process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlRow_03_FUSION_ENSEIGNANTS";

	

 



/**
 * [tMysqlRow_03_FUSION_ENSEIGNANTS process_data_begin ] stop
 */
	
	/**
	 * [tMysqlRow_03_FUSION_ENSEIGNANTS process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_03_FUSION_ENSEIGNANTS";

	

 



/**
 * [tMysqlRow_03_FUSION_ENSEIGNANTS process_data_end ] stop
 */
	
	/**
	 * [tMysqlRow_03_FUSION_ENSEIGNANTS end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_03_FUSION_ENSEIGNANTS";

	

	
        stmt_tMysqlRow_03_FUSION_ENSEIGNANTS.close();
        resourceMap.remove("stmt_tMysqlRow_03_FUSION_ENSEIGNANTS");
    resourceMap.put("statementClosed_tMysqlRow_03_FUSION_ENSEIGNANTS", true);
		if(commitEvery_tMysqlRow_03_FUSION_ENSEIGNANTS>commitCounter_tMysqlRow_03_FUSION_ENSEIGNANTS){

			
			conn_tMysqlRow_03_FUSION_ENSEIGNANTS.commit();
			
	
			commitCounter_tMysqlRow_03_FUSION_ENSEIGNANTS=0;
	
		}
			conn_tMysqlRow_03_FUSION_ENSEIGNANTS.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
    resourceMap.put("finish_tMysqlRow_03_FUSION_ENSEIGNANTS", true);
 

ok_Hash.put("tMysqlRow_03_FUSION_ENSEIGNANTS", true);
end_Hash.put("tMysqlRow_03_FUSION_ENSEIGNANTS", System.currentTimeMillis());




/**
 * [tMysqlRow_03_FUSION_ENSEIGNANTS end ] stop
 */
				}//end the resume

				
				    			if(resumeEntryMethodName == null || globalResumeTicket){
				    				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tMysqlRow_03_FUSION_ENSEIGNANTS:OnSubjobOk", "", Thread.currentThread().getId() + "", "", "", "", "", "");
								}	    				    			
					    	
								if(execStat){    	
									runStat.updateStatOnConnection("OnSubjobOk3", 0, "ok");
								} 
							
							tMysqlRow_04_ENSEIGNANT_SOURCEProcess(globalMap); 
						



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tMysqlRow_03_FUSION_ENSEIGNANTS finally ] start
	 */

	

	
	
	currentComponent="tMysqlRow_03_FUSION_ENSEIGNANTS";

	

try {
    if (resourceMap.get("statementClosed_tMysqlRow_03_FUSION_ENSEIGNANTS") == null) {
            java.sql.Statement stmtToClose_tMysqlRow_03_FUSION_ENSEIGNANTS = null;
            if ((stmtToClose_tMysqlRow_03_FUSION_ENSEIGNANTS = (java.sql.Statement) resourceMap.remove("stmt_tMysqlRow_03_FUSION_ENSEIGNANTS")) != null) {
                stmtToClose_tMysqlRow_03_FUSION_ENSEIGNANTS.close();
            }
    }
} finally {
        if(resourceMap.get("finish_tMysqlRow_03_FUSION_ENSEIGNANTS") == null){
            java.sql.Connection ctn_tMysqlRow_03_FUSION_ENSEIGNANTS = null;
            if((ctn_tMysqlRow_03_FUSION_ENSEIGNANTS = (java.sql.Connection)resourceMap.get("conn_tMysqlRow_03_FUSION_ENSEIGNANTS")) != null){
                try {
                    ctn_tMysqlRow_03_FUSION_ENSEIGNANTS.close();
                } catch (java.sql.SQLException sqlEx_tMysqlRow_03_FUSION_ENSEIGNANTS) {
                    String errorMessage_tMysqlRow_03_FUSION_ENSEIGNANTS = "failed to close the connection in tMysqlRow_03_FUSION_ENSEIGNANTS :" + sqlEx_tMysqlRow_03_FUSION_ENSEIGNANTS.getMessage();
                    System.err.println(errorMessage_tMysqlRow_03_FUSION_ENSEIGNANTS);
                }
            }
        }
    }
 



/**
 * [tMysqlRow_03_FUSION_ENSEIGNANTS finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlRow_03_FUSION_ENSEIGNANTS_SUBPROCESS_STATE", 1);
	}
	

public void tMysqlRow_04_ENSEIGNANT_SOURCEProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlRow_04_ENSEIGNANT_SOURCE_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tMysqlRow_04_ENSEIGNANT_SOURCE begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlRow_04_ENSEIGNANT_SOURCE", false);
		start_Hash.put("tMysqlRow_04_ENSEIGNANT_SOURCE", System.currentTimeMillis());
		
	
	currentComponent="tMysqlRow_04_ENSEIGNANT_SOURCE";

	
		int tos_count_tMysqlRow_04_ENSEIGNANT_SOURCE = 0;
		

	java.sql.Connection conn_tMysqlRow_04_ENSEIGNANT_SOURCE = null;
	String query_tMysqlRow_04_ENSEIGNANT_SOURCE = "";
	boolean whetherReject_tMysqlRow_04_ENSEIGNANT_SOURCE = false;
			String driverClass_tMysqlRow_04_ENSEIGNANT_SOURCE = "com.mysql.cj.jdbc.Driver";
		    java.lang.Class jdbcclazz_tMysqlRow_04_ENSEIGNANT_SOURCE = java.lang.Class.forName(driverClass_tMysqlRow_04_ENSEIGNANT_SOURCE);
		
        String properties_tMysqlRow_04_ENSEIGNANT_SOURCE = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
        if (properties_tMysqlRow_04_ENSEIGNANT_SOURCE == null || properties_tMysqlRow_04_ENSEIGNANT_SOURCE.trim().length() == 0) {
            properties_tMysqlRow_04_ENSEIGNANT_SOURCE = "allowLoadLocalInfile=true";
        }else {
            if (!properties_tMysqlRow_04_ENSEIGNANT_SOURCE.contains("allowLoadLocalInfile=")) {
                properties_tMysqlRow_04_ENSEIGNANT_SOURCE += "&allowLoadLocalInfile=true";
            }
        }

        String url_tMysqlRow_04_ENSEIGNANT_SOURCE = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties_tMysqlRow_04_ENSEIGNANT_SOURCE;
					String dbUser_tMysqlRow_04_ENSEIGNANT_SOURCE = context.mysql_user;
	        
            		
            		
            		
	final String decryptedPassword_tMysqlRow_04_ENSEIGNANT_SOURCE = context.mysql_password; 
        		   	
        	        String dbPwd_tMysqlRow_04_ENSEIGNANT_SOURCE = decryptedPassword_tMysqlRow_04_ENSEIGNANT_SOURCE;
	        
					
			conn_tMysqlRow_04_ENSEIGNANT_SOURCE = java.sql.DriverManager.getConnection(url_tMysqlRow_04_ENSEIGNANT_SOURCE,dbUser_tMysqlRow_04_ENSEIGNANT_SOURCE,dbPwd_tMysqlRow_04_ENSEIGNANT_SOURCE);
		
        resourceMap.put("conn_tMysqlRow_04_ENSEIGNANT_SOURCE", conn_tMysqlRow_04_ENSEIGNANT_SOURCE);
					if(conn_tMysqlRow_04_ENSEIGNANT_SOURCE.getAutoCommit()) {
						
				conn_tMysqlRow_04_ENSEIGNANT_SOURCE.setAutoCommit(false);
			
					}        
					int commitEvery_tMysqlRow_04_ENSEIGNANT_SOURCE = 10000;
					int commitCounter_tMysqlRow_04_ENSEIGNANT_SOURCE = 0;
				
        java.sql.Statement stmt_tMysqlRow_04_ENSEIGNANT_SOURCE = conn_tMysqlRow_04_ENSEIGNANT_SOURCE.createStatement();
        resourceMap.put("stmt_tMysqlRow_04_ENSEIGNANT_SOURCE", stmt_tMysqlRow_04_ENSEIGNANT_SOURCE);

 



/**
 * [tMysqlRow_04_ENSEIGNANT_SOURCE begin ] stop
 */
	
	/**
	 * [tMysqlRow_04_ENSEIGNANT_SOURCE main ] start
	 */

	

	
	
	currentComponent="tMysqlRow_04_ENSEIGNANT_SOURCE";

	

query_tMysqlRow_04_ENSEIGNANT_SOURCE = "INSERT IGNORE INTO enseignant_source "
+ "(id_enseignant, id_annee, code_enseignant_source, fichier_source) "
+ "SELECT DISTINCT "
+ "e.id_enseignant, "
+ "a.id_annee, "
+ "s.code_enseignant_source, "
+ "s.fichier_source "
+ "FROM stg_manuel_enseignant s "
+ "JOIN enseignant e "
+ "ON e.cle_enseignant = TRIM(s.cle_enseignant) "
+ "JOIN annee_academique a "
+ "ON a.libelle = s.annee_libelle "
+ "WHERE s.annee_libelle = '" + context.annee_academique + "' "
+ "AND s.fichier_source = '" + context.nom_source + "' "
+ "AND s.code_enseignant_source IS NOT NULL "
+ "AND TRIM(s.code_enseignant_source) <> ''";
whetherReject_tMysqlRow_04_ENSEIGNANT_SOURCE = false;
globalMap.put("tMysqlRow_04_ENSEIGNANT_SOURCE_QUERY",query_tMysqlRow_04_ENSEIGNANT_SOURCE);
try {
		stmt_tMysqlRow_04_ENSEIGNANT_SOURCE.execute(query_tMysqlRow_04_ENSEIGNANT_SOURCE);
		
	} catch (java.lang.Exception e) {
		whetherReject_tMysqlRow_04_ENSEIGNANT_SOURCE = true;
		
			throw(e);
			
	}
	
	if(!whetherReject_tMysqlRow_04_ENSEIGNANT_SOURCE) {
		
	}
	
		commitCounter_tMysqlRow_04_ENSEIGNANT_SOURCE++;
		if(commitEvery_tMysqlRow_04_ENSEIGNANT_SOURCE <= commitCounter_tMysqlRow_04_ENSEIGNANT_SOURCE) {
			
			conn_tMysqlRow_04_ENSEIGNANT_SOURCE.commit();
			
			commitCounter_tMysqlRow_04_ENSEIGNANT_SOURCE=0;
		}
		

 


	tos_count_tMysqlRow_04_ENSEIGNANT_SOURCE++;

/**
 * [tMysqlRow_04_ENSEIGNANT_SOURCE main ] stop
 */
	
	/**
	 * [tMysqlRow_04_ENSEIGNANT_SOURCE process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlRow_04_ENSEIGNANT_SOURCE";

	

 



/**
 * [tMysqlRow_04_ENSEIGNANT_SOURCE process_data_begin ] stop
 */
	
	/**
	 * [tMysqlRow_04_ENSEIGNANT_SOURCE process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_04_ENSEIGNANT_SOURCE";

	

 



/**
 * [tMysqlRow_04_ENSEIGNANT_SOURCE process_data_end ] stop
 */
	
	/**
	 * [tMysqlRow_04_ENSEIGNANT_SOURCE end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_04_ENSEIGNANT_SOURCE";

	

	
        stmt_tMysqlRow_04_ENSEIGNANT_SOURCE.close();
        resourceMap.remove("stmt_tMysqlRow_04_ENSEIGNANT_SOURCE");
    resourceMap.put("statementClosed_tMysqlRow_04_ENSEIGNANT_SOURCE", true);
		if(commitEvery_tMysqlRow_04_ENSEIGNANT_SOURCE>commitCounter_tMysqlRow_04_ENSEIGNANT_SOURCE){

			
			conn_tMysqlRow_04_ENSEIGNANT_SOURCE.commit();
			
	
			commitCounter_tMysqlRow_04_ENSEIGNANT_SOURCE=0;
	
		}
			conn_tMysqlRow_04_ENSEIGNANT_SOURCE.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
    resourceMap.put("finish_tMysqlRow_04_ENSEIGNANT_SOURCE", true);
 

ok_Hash.put("tMysqlRow_04_ENSEIGNANT_SOURCE", true);
end_Hash.put("tMysqlRow_04_ENSEIGNANT_SOURCE", System.currentTimeMillis());




/**
 * [tMysqlRow_04_ENSEIGNANT_SOURCE end ] stop
 */
				}//end the resume

				
				    			if(resumeEntryMethodName == null || globalResumeTicket){
				    				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tMysqlRow_04_ENSEIGNANT_SOURCE:OnSubjobOk", "", Thread.currentThread().getId() + "", "", "", "", "", "");
								}	    				    			
					    	
								if(execStat){    	
									runStat.updateStatOnConnection("OnSubjobOk4", 0, "ok");
								} 
							
							tMysqlRow_05_FUSION_DATESProcess(globalMap); 
						



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tMysqlRow_04_ENSEIGNANT_SOURCE finally ] start
	 */

	

	
	
	currentComponent="tMysqlRow_04_ENSEIGNANT_SOURCE";

	

try {
    if (resourceMap.get("statementClosed_tMysqlRow_04_ENSEIGNANT_SOURCE") == null) {
            java.sql.Statement stmtToClose_tMysqlRow_04_ENSEIGNANT_SOURCE = null;
            if ((stmtToClose_tMysqlRow_04_ENSEIGNANT_SOURCE = (java.sql.Statement) resourceMap.remove("stmt_tMysqlRow_04_ENSEIGNANT_SOURCE")) != null) {
                stmtToClose_tMysqlRow_04_ENSEIGNANT_SOURCE.close();
            }
    }
} finally {
        if(resourceMap.get("finish_tMysqlRow_04_ENSEIGNANT_SOURCE") == null){
            java.sql.Connection ctn_tMysqlRow_04_ENSEIGNANT_SOURCE = null;
            if((ctn_tMysqlRow_04_ENSEIGNANT_SOURCE = (java.sql.Connection)resourceMap.get("conn_tMysqlRow_04_ENSEIGNANT_SOURCE")) != null){
                try {
                    ctn_tMysqlRow_04_ENSEIGNANT_SOURCE.close();
                } catch (java.sql.SQLException sqlEx_tMysqlRow_04_ENSEIGNANT_SOURCE) {
                    String errorMessage_tMysqlRow_04_ENSEIGNANT_SOURCE = "failed to close the connection in tMysqlRow_04_ENSEIGNANT_SOURCE :" + sqlEx_tMysqlRow_04_ENSEIGNANT_SOURCE.getMessage();
                    System.err.println(errorMessage_tMysqlRow_04_ENSEIGNANT_SOURCE);
                }
            }
        }
    }
 



/**
 * [tMysqlRow_04_ENSEIGNANT_SOURCE finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlRow_04_ENSEIGNANT_SOURCE_SUBPROCESS_STATE", 1);
	}
	

public void tMysqlRow_05_FUSION_DATESProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlRow_05_FUSION_DATES_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tMysqlRow_05_FUSION_DATES begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlRow_05_FUSION_DATES", false);
		start_Hash.put("tMysqlRow_05_FUSION_DATES", System.currentTimeMillis());
		
	
	currentComponent="tMysqlRow_05_FUSION_DATES";

	
		int tos_count_tMysqlRow_05_FUSION_DATES = 0;
		

	java.sql.Connection conn_tMysqlRow_05_FUSION_DATES = null;
	String query_tMysqlRow_05_FUSION_DATES = "";
	boolean whetherReject_tMysqlRow_05_FUSION_DATES = false;
			String driverClass_tMysqlRow_05_FUSION_DATES = "com.mysql.cj.jdbc.Driver";
		    java.lang.Class jdbcclazz_tMysqlRow_05_FUSION_DATES = java.lang.Class.forName(driverClass_tMysqlRow_05_FUSION_DATES);
		
        String properties_tMysqlRow_05_FUSION_DATES = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
        if (properties_tMysqlRow_05_FUSION_DATES == null || properties_tMysqlRow_05_FUSION_DATES.trim().length() == 0) {
            properties_tMysqlRow_05_FUSION_DATES = "allowLoadLocalInfile=true";
        }else {
            if (!properties_tMysqlRow_05_FUSION_DATES.contains("allowLoadLocalInfile=")) {
                properties_tMysqlRow_05_FUSION_DATES += "&allowLoadLocalInfile=true";
            }
        }

        String url_tMysqlRow_05_FUSION_DATES = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties_tMysqlRow_05_FUSION_DATES;
					String dbUser_tMysqlRow_05_FUSION_DATES = context.mysql_user;
	        
            		
            		
            		
	final String decryptedPassword_tMysqlRow_05_FUSION_DATES = context.mysql_password; 
        		   	
        	        String dbPwd_tMysqlRow_05_FUSION_DATES = decryptedPassword_tMysqlRow_05_FUSION_DATES;
	        
					
			conn_tMysqlRow_05_FUSION_DATES = java.sql.DriverManager.getConnection(url_tMysqlRow_05_FUSION_DATES,dbUser_tMysqlRow_05_FUSION_DATES,dbPwd_tMysqlRow_05_FUSION_DATES);
		
        resourceMap.put("conn_tMysqlRow_05_FUSION_DATES", conn_tMysqlRow_05_FUSION_DATES);
					if(conn_tMysqlRow_05_FUSION_DATES.getAutoCommit()) {
						
				conn_tMysqlRow_05_FUSION_DATES.setAutoCommit(false);
			
					}        
					int commitEvery_tMysqlRow_05_FUSION_DATES = 10000;
					int commitCounter_tMysqlRow_05_FUSION_DATES = 0;
				
        java.sql.Statement stmt_tMysqlRow_05_FUSION_DATES = conn_tMysqlRow_05_FUSION_DATES.createStatement();
        resourceMap.put("stmt_tMysqlRow_05_FUSION_DATES", stmt_tMysqlRow_05_FUSION_DATES);

 



/**
 * [tMysqlRow_05_FUSION_DATES begin ] stop
 */
	
	/**
	 * [tMysqlRow_05_FUSION_DATES main ] start
	 */

	

	
	
	currentComponent="tMysqlRow_05_FUSION_DATES";

	

query_tMysqlRow_05_FUSION_DATES = "INSERT INTO date_stage "
+ "(id_annee, code_date_source, date_soutenance, fichier_source) "
+ "SELECT "
+ "a.id_annee, "
+ "s.code_date_source, "
+ "MAX(s.date_soutenance), "
+ "s.fichier_source "
+ "FROM stg_manuel_date s "
+ "JOIN annee_academique a "
+ "ON a.libelle = s.annee_libelle "
+ "WHERE s.annee_libelle = '" + context.annee_academique + "' "
+ "AND s.fichier_source = '" + context.nom_source + "' "
+ "AND s.code_date_source IS NOT NULL "
+ "GROUP BY a.id_annee, s.code_date_source, s.fichier_source "
+ "ON DUPLICATE KEY UPDATE "
+ "date_soutenance = VALUES(date_soutenance), "
+ "fichier_source = VALUES(fichier_source)";
whetherReject_tMysqlRow_05_FUSION_DATES = false;
globalMap.put("tMysqlRow_05_FUSION_DATES_QUERY",query_tMysqlRow_05_FUSION_DATES);
try {
		stmt_tMysqlRow_05_FUSION_DATES.execute(query_tMysqlRow_05_FUSION_DATES);
		
	} catch (java.lang.Exception e) {
		whetherReject_tMysqlRow_05_FUSION_DATES = true;
		
			throw(e);
			
	}
	
	if(!whetherReject_tMysqlRow_05_FUSION_DATES) {
		
	}
	
		commitCounter_tMysqlRow_05_FUSION_DATES++;
		if(commitEvery_tMysqlRow_05_FUSION_DATES <= commitCounter_tMysqlRow_05_FUSION_DATES) {
			
			conn_tMysqlRow_05_FUSION_DATES.commit();
			
			commitCounter_tMysqlRow_05_FUSION_DATES=0;
		}
		

 


	tos_count_tMysqlRow_05_FUSION_DATES++;

/**
 * [tMysqlRow_05_FUSION_DATES main ] stop
 */
	
	/**
	 * [tMysqlRow_05_FUSION_DATES process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlRow_05_FUSION_DATES";

	

 



/**
 * [tMysqlRow_05_FUSION_DATES process_data_begin ] stop
 */
	
	/**
	 * [tMysqlRow_05_FUSION_DATES process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_05_FUSION_DATES";

	

 



/**
 * [tMysqlRow_05_FUSION_DATES process_data_end ] stop
 */
	
	/**
	 * [tMysqlRow_05_FUSION_DATES end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_05_FUSION_DATES";

	

	
        stmt_tMysqlRow_05_FUSION_DATES.close();
        resourceMap.remove("stmt_tMysqlRow_05_FUSION_DATES");
    resourceMap.put("statementClosed_tMysqlRow_05_FUSION_DATES", true);
		if(commitEvery_tMysqlRow_05_FUSION_DATES>commitCounter_tMysqlRow_05_FUSION_DATES){

			
			conn_tMysqlRow_05_FUSION_DATES.commit();
			
	
			commitCounter_tMysqlRow_05_FUSION_DATES=0;
	
		}
			conn_tMysqlRow_05_FUSION_DATES.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
    resourceMap.put("finish_tMysqlRow_05_FUSION_DATES", true);
 

ok_Hash.put("tMysqlRow_05_FUSION_DATES", true);
end_Hash.put("tMysqlRow_05_FUSION_DATES", System.currentTimeMillis());




/**
 * [tMysqlRow_05_FUSION_DATES end ] stop
 */
				}//end the resume

				
				    			if(resumeEntryMethodName == null || globalResumeTicket){
				    				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tMysqlRow_05_FUSION_DATES:OnSubjobOk", "", Thread.currentThread().getId() + "", "", "", "", "", "");
								}	    				    			
					    	
								if(execStat){    	
									runStat.updateStatOnConnection("OnSubjobOk5", 0, "ok");
								} 
							
							tMysqlRow_06_FUSION_STAGESProcess(globalMap); 
						



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tMysqlRow_05_FUSION_DATES finally ] start
	 */

	

	
	
	currentComponent="tMysqlRow_05_FUSION_DATES";

	

try {
    if (resourceMap.get("statementClosed_tMysqlRow_05_FUSION_DATES") == null) {
            java.sql.Statement stmtToClose_tMysqlRow_05_FUSION_DATES = null;
            if ((stmtToClose_tMysqlRow_05_FUSION_DATES = (java.sql.Statement) resourceMap.remove("stmt_tMysqlRow_05_FUSION_DATES")) != null) {
                stmtToClose_tMysqlRow_05_FUSION_DATES.close();
            }
    }
} finally {
        if(resourceMap.get("finish_tMysqlRow_05_FUSION_DATES") == null){
            java.sql.Connection ctn_tMysqlRow_05_FUSION_DATES = null;
            if((ctn_tMysqlRow_05_FUSION_DATES = (java.sql.Connection)resourceMap.get("conn_tMysqlRow_05_FUSION_DATES")) != null){
                try {
                    ctn_tMysqlRow_05_FUSION_DATES.close();
                } catch (java.sql.SQLException sqlEx_tMysqlRow_05_FUSION_DATES) {
                    String errorMessage_tMysqlRow_05_FUSION_DATES = "failed to close the connection in tMysqlRow_05_FUSION_DATES :" + sqlEx_tMysqlRow_05_FUSION_DATES.getMessage();
                    System.err.println(errorMessage_tMysqlRow_05_FUSION_DATES);
                }
            }
        }
    }
 



/**
 * [tMysqlRow_05_FUSION_DATES finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlRow_05_FUSION_DATES_SUBPROCESS_STATE", 1);
	}
	

public void tMysqlRow_06_FUSION_STAGESProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlRow_06_FUSION_STAGES_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tMysqlRow_06_FUSION_STAGES begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlRow_06_FUSION_STAGES", false);
		start_Hash.put("tMysqlRow_06_FUSION_STAGES", System.currentTimeMillis());
		
	
	currentComponent="tMysqlRow_06_FUSION_STAGES";

	
		int tos_count_tMysqlRow_06_FUSION_STAGES = 0;
		

	java.sql.Connection conn_tMysqlRow_06_FUSION_STAGES = null;
	String query_tMysqlRow_06_FUSION_STAGES = "";
	boolean whetherReject_tMysqlRow_06_FUSION_STAGES = false;
			String driverClass_tMysqlRow_06_FUSION_STAGES = "com.mysql.cj.jdbc.Driver";
		    java.lang.Class jdbcclazz_tMysqlRow_06_FUSION_STAGES = java.lang.Class.forName(driverClass_tMysqlRow_06_FUSION_STAGES);
		
        String properties_tMysqlRow_06_FUSION_STAGES = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
        if (properties_tMysqlRow_06_FUSION_STAGES == null || properties_tMysqlRow_06_FUSION_STAGES.trim().length() == 0) {
            properties_tMysqlRow_06_FUSION_STAGES = "allowLoadLocalInfile=true";
        }else {
            if (!properties_tMysqlRow_06_FUSION_STAGES.contains("allowLoadLocalInfile=")) {
                properties_tMysqlRow_06_FUSION_STAGES += "&allowLoadLocalInfile=true";
            }
        }

        String url_tMysqlRow_06_FUSION_STAGES = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties_tMysqlRow_06_FUSION_STAGES;
					String dbUser_tMysqlRow_06_FUSION_STAGES = context.mysql_user;
	        
            		
            		
            		
	final String decryptedPassword_tMysqlRow_06_FUSION_STAGES = context.mysql_password; 
        		   	
        	        String dbPwd_tMysqlRow_06_FUSION_STAGES = decryptedPassword_tMysqlRow_06_FUSION_STAGES;
	        
					
			conn_tMysqlRow_06_FUSION_STAGES = java.sql.DriverManager.getConnection(url_tMysqlRow_06_FUSION_STAGES,dbUser_tMysqlRow_06_FUSION_STAGES,dbPwd_tMysqlRow_06_FUSION_STAGES);
		
        resourceMap.put("conn_tMysqlRow_06_FUSION_STAGES", conn_tMysqlRow_06_FUSION_STAGES);
					if(conn_tMysqlRow_06_FUSION_STAGES.getAutoCommit()) {
						
				conn_tMysqlRow_06_FUSION_STAGES.setAutoCommit(false);
			
					}        
					int commitEvery_tMysqlRow_06_FUSION_STAGES = 10000;
					int commitCounter_tMysqlRow_06_FUSION_STAGES = 0;
				
        java.sql.Statement stmt_tMysqlRow_06_FUSION_STAGES = conn_tMysqlRow_06_FUSION_STAGES.createStatement();
        resourceMap.put("stmt_tMysqlRow_06_FUSION_STAGES", stmt_tMysqlRow_06_FUSION_STAGES);

 



/**
 * [tMysqlRow_06_FUSION_STAGES begin ] stop
 */
	
	/**
	 * [tMysqlRow_06_FUSION_STAGES main ] start
	 */

	

	
	
	currentComponent="tMysqlRow_06_FUSION_STAGES";

	

query_tMysqlRow_06_FUSION_STAGES = "INSERT INTO stage ("
+ "id_annee, "
+ "code_sujet_source, "
+ "sujet, "
+ "type_stage_source, "
+ "societe_id_source, "
+ "id_date, "
+ "id_encadrant, "
+ "id_rapporteur, "
+ "id_president, "
+ "id_membre, "
+ "id_encadrant_2, "
+ "salle_source, "
+ "seance_source, "
+ "fichier_source, "
+ "score_completude"
+ ") "
+ "SELECT "
+ "a.id_annee, "
+ "s.code_sujet_source, "
+ "s.sujet, "
+ "s.type_stage_source, "
+ "s.societe_id_source, "
+ "d.id_date, "
+ "enc.id_enseignant, "
+ "rap.id_enseignant, "
+ "pre.id_enseignant, "
+ "mem.id_enseignant, "
+ "enc2.id_enseignant, "
+ "s.salle_source, "
+ "s.seance_source, "
+ "s.fichier_source, "
+ "COALESCE(s.score_completude, 0) "
+ "FROM stg_manuel_stage s "
+ "JOIN annee_academique a "
+ "ON a.libelle = s.annee_libelle "
+ "LEFT JOIN date_stage d "
+ "ON d.id_annee = a.id_annee "
+ "AND d.code_date_source = s.code_date_source "
+ "LEFT JOIN enseignant_source es_enc "
+ "ON es_enc.id_annee = a.id_annee "
+ "AND es_enc.code_enseignant_source = s.code_encadrant_source "
+ "LEFT JOIN enseignant enc "
+ "ON enc.id_enseignant = es_enc.id_enseignant "
+ "LEFT JOIN enseignant_source es_rap "
+ "ON es_rap.id_annee = a.id_annee "
+ "AND es_rap.code_enseignant_source = s.code_rapporteur_source "
+ "LEFT JOIN enseignant rap "
+ "ON rap.id_enseignant = es_rap.id_enseignant "
+ "LEFT JOIN enseignant_source es_pre "
+ "ON es_pre.id_annee = a.id_annee "
+ "AND es_pre.code_enseignant_source = s.code_president_source "
+ "LEFT JOIN enseignant pre "
+ "ON pre.id_enseignant = es_pre.id_enseignant "
+ "LEFT JOIN enseignant_source es_mem "
+ "ON es_mem.id_annee = a.id_annee "
+ "AND es_mem.code_enseignant_source = s.code_membre_source "
+ "LEFT JOIN enseignant mem "
+ "ON mem.id_enseignant = es_mem.id_enseignant "
+ "LEFT JOIN enseignant_source es_enc2 "
+ "ON es_enc2.id_annee = a.id_annee "
+ "AND es_enc2.code_enseignant_source = s.code_encadrant2_source "
+ "LEFT JOIN enseignant enc2 "
+ "ON enc2.id_enseignant = es_enc2.id_enseignant "
+ "WHERE s.annee_libelle = '" + context.annee_academique + "' "
+ "AND s.fichier_source = '" + context.nom_source + "' "
+ "AND s.code_sujet_source IS NOT NULL "
+ "AND TRIM(s.code_sujet_source) <> '' "
+ "ON DUPLICATE KEY UPDATE "
+ "stage.sujet = VALUES(sujet), "
+ "stage.type_stage_source = VALUES(type_stage_source), "
+ "stage.societe_id_source = VALUES(societe_id_source), "
+ "stage.id_date = VALUES(id_date), "
+ "stage.id_encadrant = VALUES(id_encadrant), "
+ "stage.id_rapporteur = VALUES(id_rapporteur), "
+ "stage.id_president = VALUES(id_president), "
+ "stage.id_membre = VALUES(id_membre), "
+ "stage.id_encadrant_2 = VALUES(id_encadrant_2), "
+ "stage.salle_source = VALUES(salle_source), "
+ "stage.seance_source = VALUES(seance_source), "
+ "stage.fichier_source = VALUES(fichier_source), "
+ "stage.score_completude = GREATEST(stage.score_completude, VALUES(score_completude))";
whetherReject_tMysqlRow_06_FUSION_STAGES = false;
globalMap.put("tMysqlRow_06_FUSION_STAGES_QUERY",query_tMysqlRow_06_FUSION_STAGES);
try {
		stmt_tMysqlRow_06_FUSION_STAGES.execute(query_tMysqlRow_06_FUSION_STAGES);
		
	} catch (java.lang.Exception e) {
		whetherReject_tMysqlRow_06_FUSION_STAGES = true;
		
			throw(e);
			
	}
	
	if(!whetherReject_tMysqlRow_06_FUSION_STAGES) {
		
	}
	
		commitCounter_tMysqlRow_06_FUSION_STAGES++;
		if(commitEvery_tMysqlRow_06_FUSION_STAGES <= commitCounter_tMysqlRow_06_FUSION_STAGES) {
			
			conn_tMysqlRow_06_FUSION_STAGES.commit();
			
			commitCounter_tMysqlRow_06_FUSION_STAGES=0;
		}
		

 


	tos_count_tMysqlRow_06_FUSION_STAGES++;

/**
 * [tMysqlRow_06_FUSION_STAGES main ] stop
 */
	
	/**
	 * [tMysqlRow_06_FUSION_STAGES process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlRow_06_FUSION_STAGES";

	

 



/**
 * [tMysqlRow_06_FUSION_STAGES process_data_begin ] stop
 */
	
	/**
	 * [tMysqlRow_06_FUSION_STAGES process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_06_FUSION_STAGES";

	

 



/**
 * [tMysqlRow_06_FUSION_STAGES process_data_end ] stop
 */
	
	/**
	 * [tMysqlRow_06_FUSION_STAGES end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_06_FUSION_STAGES";

	

	
        stmt_tMysqlRow_06_FUSION_STAGES.close();
        resourceMap.remove("stmt_tMysqlRow_06_FUSION_STAGES");
    resourceMap.put("statementClosed_tMysqlRow_06_FUSION_STAGES", true);
		if(commitEvery_tMysqlRow_06_FUSION_STAGES>commitCounter_tMysqlRow_06_FUSION_STAGES){

			
			conn_tMysqlRow_06_FUSION_STAGES.commit();
			
	
			commitCounter_tMysqlRow_06_FUSION_STAGES=0;
	
		}
			conn_tMysqlRow_06_FUSION_STAGES.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
    resourceMap.put("finish_tMysqlRow_06_FUSION_STAGES", true);
 

ok_Hash.put("tMysqlRow_06_FUSION_STAGES", true);
end_Hash.put("tMysqlRow_06_FUSION_STAGES", System.currentTimeMillis());




/**
 * [tMysqlRow_06_FUSION_STAGES end ] stop
 */
				}//end the resume

				
				    			if(resumeEntryMethodName == null || globalResumeTicket){
				    				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tMysqlRow_06_FUSION_STAGES:OnSubjobOk", "", Thread.currentThread().getId() + "", "", "", "", "", "");
								}	    				    			
					    	
								if(execStat){    	
									runStat.updateStatOnConnection("OnSubjobOk6", 0, "ok");
								} 
							
							tMysqlRow_07_ETUDIANT_STAGEProcess(globalMap); 
						



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tMysqlRow_06_FUSION_STAGES finally ] start
	 */

	

	
	
	currentComponent="tMysqlRow_06_FUSION_STAGES";

	

try {
    if (resourceMap.get("statementClosed_tMysqlRow_06_FUSION_STAGES") == null) {
            java.sql.Statement stmtToClose_tMysqlRow_06_FUSION_STAGES = null;
            if ((stmtToClose_tMysqlRow_06_FUSION_STAGES = (java.sql.Statement) resourceMap.remove("stmt_tMysqlRow_06_FUSION_STAGES")) != null) {
                stmtToClose_tMysqlRow_06_FUSION_STAGES.close();
            }
    }
} finally {
        if(resourceMap.get("finish_tMysqlRow_06_FUSION_STAGES") == null){
            java.sql.Connection ctn_tMysqlRow_06_FUSION_STAGES = null;
            if((ctn_tMysqlRow_06_FUSION_STAGES = (java.sql.Connection)resourceMap.get("conn_tMysqlRow_06_FUSION_STAGES")) != null){
                try {
                    ctn_tMysqlRow_06_FUSION_STAGES.close();
                } catch (java.sql.SQLException sqlEx_tMysqlRow_06_FUSION_STAGES) {
                    String errorMessage_tMysqlRow_06_FUSION_STAGES = "failed to close the connection in tMysqlRow_06_FUSION_STAGES :" + sqlEx_tMysqlRow_06_FUSION_STAGES.getMessage();
                    System.err.println(errorMessage_tMysqlRow_06_FUSION_STAGES);
                }
            }
        }
    }
 



/**
 * [tMysqlRow_06_FUSION_STAGES finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlRow_06_FUSION_STAGES_SUBPROCESS_STATE", 1);
	}
	

public void tMysqlRow_07_ETUDIANT_STAGEProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlRow_07_ETUDIANT_STAGE_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;



		


	
	/**
	 * [tMysqlRow_07_ETUDIANT_STAGE begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlRow_07_ETUDIANT_STAGE", false);
		start_Hash.put("tMysqlRow_07_ETUDIANT_STAGE", System.currentTimeMillis());
		
	
	currentComponent="tMysqlRow_07_ETUDIANT_STAGE";

	
		int tos_count_tMysqlRow_07_ETUDIANT_STAGE = 0;
		

	java.sql.Connection conn_tMysqlRow_07_ETUDIANT_STAGE = null;
	String query_tMysqlRow_07_ETUDIANT_STAGE = "";
	boolean whetherReject_tMysqlRow_07_ETUDIANT_STAGE = false;
			String driverClass_tMysqlRow_07_ETUDIANT_STAGE = "com.mysql.cj.jdbc.Driver";
		    java.lang.Class jdbcclazz_tMysqlRow_07_ETUDIANT_STAGE = java.lang.Class.forName(driverClass_tMysqlRow_07_ETUDIANT_STAGE);
		
        String properties_tMysqlRow_07_ETUDIANT_STAGE = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8&connectionCollation=utf8mb4_unicode_ci";
        if (properties_tMysqlRow_07_ETUDIANT_STAGE == null || properties_tMysqlRow_07_ETUDIANT_STAGE.trim().length() == 0) {
            properties_tMysqlRow_07_ETUDIANT_STAGE = "allowLoadLocalInfile=true";
        }else {
            if (!properties_tMysqlRow_07_ETUDIANT_STAGE.contains("allowLoadLocalInfile=")) {
                properties_tMysqlRow_07_ETUDIANT_STAGE += "&allowLoadLocalInfile=true";
            }
        }

        String url_tMysqlRow_07_ETUDIANT_STAGE = "jdbc:mysql://" + context.mysql_host + ":" + context.mysql_port + "/" + context.mysql_database + "?" + properties_tMysqlRow_07_ETUDIANT_STAGE;
					String dbUser_tMysqlRow_07_ETUDIANT_STAGE = context.mysql_user;
	        
            		
            		
            		
	final String decryptedPassword_tMysqlRow_07_ETUDIANT_STAGE = context.mysql_password; 
        		   	
        	        String dbPwd_tMysqlRow_07_ETUDIANT_STAGE = decryptedPassword_tMysqlRow_07_ETUDIANT_STAGE;
	        
					
			conn_tMysqlRow_07_ETUDIANT_STAGE = java.sql.DriverManager.getConnection(url_tMysqlRow_07_ETUDIANT_STAGE,dbUser_tMysqlRow_07_ETUDIANT_STAGE,dbPwd_tMysqlRow_07_ETUDIANT_STAGE);
		
        resourceMap.put("conn_tMysqlRow_07_ETUDIANT_STAGE", conn_tMysqlRow_07_ETUDIANT_STAGE);
					if(conn_tMysqlRow_07_ETUDIANT_STAGE.getAutoCommit()) {
						
				conn_tMysqlRow_07_ETUDIANT_STAGE.setAutoCommit(false);
			
					}        
					int commitEvery_tMysqlRow_07_ETUDIANT_STAGE = 10000;
					int commitCounter_tMysqlRow_07_ETUDIANT_STAGE = 0;
				
        java.sql.Statement stmt_tMysqlRow_07_ETUDIANT_STAGE = conn_tMysqlRow_07_ETUDIANT_STAGE.createStatement();
        resourceMap.put("stmt_tMysqlRow_07_ETUDIANT_STAGE", stmt_tMysqlRow_07_ETUDIANT_STAGE);

 



/**
 * [tMysqlRow_07_ETUDIANT_STAGE begin ] stop
 */
	
	/**
	 * [tMysqlRow_07_ETUDIANT_STAGE main ] start
	 */

	

	
	
	currentComponent="tMysqlRow_07_ETUDIANT_STAGE";

	

query_tMysqlRow_07_ETUDIANT_STAGE = "INSERT IGNORE INTO etudiant_stage (id_etudiant, id_stage) "
+ "SELECT DISTINCT "
+ "e.id_etudiant, "
+ "st.id_stage "
+ "FROM stg_manuel_etudiant s "
+ "JOIN annee_academique a "
+ "ON a.libelle = s.annee_libelle "
+ "JOIN etudiant e "
+ "ON e.identifiant = TRIM(s.identifiant) "
+ "JOIN stage st "
+ "ON st.id_annee = a.id_annee "
+ "AND st.code_sujet_source = s.code_sujet_source "
+ "WHERE s.annee_libelle = '" + context.annee_academique + "' "
+ "AND s.fichier_source = '" + context.nom_source + "' "
+ "AND s.identifiant IS NOT NULL "
+ "AND TRIM(s.identifiant) <> '' "
+ "AND s.code_sujet_source IS NOT NULL "
+ "AND TRIM(s.code_sujet_source) <> ''";
whetherReject_tMysqlRow_07_ETUDIANT_STAGE = false;
globalMap.put("tMysqlRow_07_ETUDIANT_STAGE_QUERY",query_tMysqlRow_07_ETUDIANT_STAGE);
try {
		stmt_tMysqlRow_07_ETUDIANT_STAGE.execute(query_tMysqlRow_07_ETUDIANT_STAGE);
		
	} catch (java.lang.Exception e) {
		whetherReject_tMysqlRow_07_ETUDIANT_STAGE = true;
		
			throw(e);
			
	}
	
	if(!whetherReject_tMysqlRow_07_ETUDIANT_STAGE) {
		
	}
	
		commitCounter_tMysqlRow_07_ETUDIANT_STAGE++;
		if(commitEvery_tMysqlRow_07_ETUDIANT_STAGE <= commitCounter_tMysqlRow_07_ETUDIANT_STAGE) {
			
			conn_tMysqlRow_07_ETUDIANT_STAGE.commit();
			
			commitCounter_tMysqlRow_07_ETUDIANT_STAGE=0;
		}
		

 


	tos_count_tMysqlRow_07_ETUDIANT_STAGE++;

/**
 * [tMysqlRow_07_ETUDIANT_STAGE main ] stop
 */
	
	/**
	 * [tMysqlRow_07_ETUDIANT_STAGE process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlRow_07_ETUDIANT_STAGE";

	

 



/**
 * [tMysqlRow_07_ETUDIANT_STAGE process_data_begin ] stop
 */
	
	/**
	 * [tMysqlRow_07_ETUDIANT_STAGE process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_07_ETUDIANT_STAGE";

	

 



/**
 * [tMysqlRow_07_ETUDIANT_STAGE process_data_end ] stop
 */
	
	/**
	 * [tMysqlRow_07_ETUDIANT_STAGE end ] start
	 */

	

	
	
	currentComponent="tMysqlRow_07_ETUDIANT_STAGE";

	

	
        stmt_tMysqlRow_07_ETUDIANT_STAGE.close();
        resourceMap.remove("stmt_tMysqlRow_07_ETUDIANT_STAGE");
    resourceMap.put("statementClosed_tMysqlRow_07_ETUDIANT_STAGE", true);
		if(commitEvery_tMysqlRow_07_ETUDIANT_STAGE>commitCounter_tMysqlRow_07_ETUDIANT_STAGE){

			
			conn_tMysqlRow_07_ETUDIANT_STAGE.commit();
			
	
			commitCounter_tMysqlRow_07_ETUDIANT_STAGE=0;
	
		}
			conn_tMysqlRow_07_ETUDIANT_STAGE.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
    resourceMap.put("finish_tMysqlRow_07_ETUDIANT_STAGE", true);
 

ok_Hash.put("tMysqlRow_07_ETUDIANT_STAGE", true);
end_Hash.put("tMysqlRow_07_ETUDIANT_STAGE", System.currentTimeMillis());

				if(execStat){   
   	 				runStat.updateStatOnConnection("OnComponentOk6", 0, "ok");
				}
				tRunJob_6Process(globalMap);



/**
 * [tMysqlRow_07_ETUDIANT_STAGE end ] stop
 */
				}//end the resume

				



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tMysqlRow_07_ETUDIANT_STAGE finally ] start
	 */

	

	
	
	currentComponent="tMysqlRow_07_ETUDIANT_STAGE";

	

try {
    if (resourceMap.get("statementClosed_tMysqlRow_07_ETUDIANT_STAGE") == null) {
            java.sql.Statement stmtToClose_tMysqlRow_07_ETUDIANT_STAGE = null;
            if ((stmtToClose_tMysqlRow_07_ETUDIANT_STAGE = (java.sql.Statement) resourceMap.remove("stmt_tMysqlRow_07_ETUDIANT_STAGE")) != null) {
                stmtToClose_tMysqlRow_07_ETUDIANT_STAGE.close();
            }
    }
} finally {
        if(resourceMap.get("finish_tMysqlRow_07_ETUDIANT_STAGE") == null){
            java.sql.Connection ctn_tMysqlRow_07_ETUDIANT_STAGE = null;
            if((ctn_tMysqlRow_07_ETUDIANT_STAGE = (java.sql.Connection)resourceMap.get("conn_tMysqlRow_07_ETUDIANT_STAGE")) != null){
                try {
                    ctn_tMysqlRow_07_ETUDIANT_STAGE.close();
                } catch (java.sql.SQLException sqlEx_tMysqlRow_07_ETUDIANT_STAGE) {
                    String errorMessage_tMysqlRow_07_ETUDIANT_STAGE = "failed to close the connection in tMysqlRow_07_ETUDIANT_STAGE :" + sqlEx_tMysqlRow_07_ETUDIANT_STAGE.getMessage();
                    System.err.println(errorMessage_tMysqlRow_07_ETUDIANT_STAGE);
                }
            }
        }
    }
 



/**
 * [tMysqlRow_07_ETUDIANT_STAGE finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlRow_07_ETUDIANT_STAGE_SUBPROCESS_STATE", 1);
	}
	

public void tRunJob_6Process(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tRunJob_6_SUBPROCESS_STATE", 0);

 final boolean execStat = this.execStat;
	
		String iterateId = "";
	
	
	String currentComponent = "";
	java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

	try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { //start the resume
				globalResumeTicket = true;





	
	/**
	 * [tRunJob_6 begin ] start
	 */

	

	
		
		ok_Hash.put("tRunJob_6", false);
		start_Hash.put("tRunJob_6", System.currentTimeMillis());
		
	
	currentComponent="tRunJob_6";

	
		int tos_count_tRunJob_6 = 0;
		


 



/**
 * [tRunJob_6 begin ] stop
 */
	
	/**
	 * [tRunJob_6 main ] start
	 */

	

	
	
	currentComponent="tRunJob_6";

	
	java.util.List<String> paraList_tRunJob_6 = new java.util.ArrayList<String>();
	
	        				paraList_tRunJob_6.add("--father_pid="+pid);
	      			
	        				paraList_tRunJob_6.add("--root_pid="+rootPid);
	      			
	        				paraList_tRunJob_6.add("--father_node=tRunJob_6");
	      			
	        				paraList_tRunJob_6.add("--context=Default");
	      			
		if(enableLogStash){
			paraList_tRunJob_6.add("--audit.enabled="+enableLogStash);
		}
		
	//for feature:10589
	
		paraList_tRunJob_6.add("--stat_port=" + portStats);
	

	if(resuming_logs_dir_path != null){
		paraList_tRunJob_6.add("--resuming_logs_dir_path=" + resuming_logs_dir_path);
	}
	String childResumePath_tRunJob_6 = ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path);
	String tRunJobName_tRunJob_6 = ResumeUtil.getRighttRunJob(resuming_checkpoint_path);
	if("tRunJob_6".equals(tRunJobName_tRunJob_6) && childResumePath_tRunJob_6 != null){
		paraList_tRunJob_6.add("--resuming_checkpoint_path=" + ResumeUtil.getChildJobCheckPointPath(resuming_checkpoint_path));
	}
	paraList_tRunJob_6.add("--parent_part_launcher=JOB:" + jobName + "/NODE:tRunJob_6");
	
	java.util.Map<String, Object> parentContextMap_tRunJob_6 = new java.util.HashMap<String, Object>();

	
		
		context.synchronizeContext();
            class ContextProcessor_tRunJob_6 {
                    private void transmitContext_0() {
                    parentContextMap_tRunJob_6.put("annee_academique", context.annee_academique);
                    paraList_tRunJob_6.add("--context_type " + "annee_academique" + "=" + "id_String");
                    parentContextMap_tRunJob_6.put("nom_source", context.nom_source);
                    paraList_tRunJob_6.add("--context_type " + "nom_source" + "=" + "id_String");
                    parentContextMap_tRunJob_6.put("mysql_host", context.mysql_host);
                    paraList_tRunJob_6.add("--context_type " + "mysql_host" + "=" + "id_String");
                    parentContextMap_tRunJob_6.put("mysql_port", context.mysql_port);
                    paraList_tRunJob_6.add("--context_type " + "mysql_port" + "=" + "id_String");
                    parentContextMap_tRunJob_6.put("mysql_database", context.mysql_database);
                    paraList_tRunJob_6.add("--context_type " + "mysql_database" + "=" + "id_String");
                    parentContextMap_tRunJob_6.put("mysql_user", context.mysql_user);
                    paraList_tRunJob_6.add("--context_type " + "mysql_user" + "=" + "id_String");
                    parentContextMap_tRunJob_6.put("mysql_password", context.mysql_password);
                    paraList_tRunJob_6.add("--context_type " + "mysql_password" + "=" + "id_String");
                    parentContextMap_tRunJob_6.put("fichier_access", context.fichier_access);
                    paraList_tRunJob_6.add("--context_type " + "fichier_access" + "=" + "id_String");
                        }
                    public void transmitAllContext() {
                        transmitContext_0();
                    }
            }
            new ContextProcessor_tRunJob_6().transmitAllContext();
		java.util.Enumeration<?> propertyNames_tRunJob_6 = context.propertyNames();
		while (propertyNames_tRunJob_6.hasMoreElements()) {
			String key_tRunJob_6 = (String) propertyNames_tRunJob_6.nextElement();
			Object value_tRunJob_6 = (Object) context.get(key_tRunJob_6);
			if(value_tRunJob_6!=null) {  
				paraList_tRunJob_6.add("--context_param " + key_tRunJob_6 + "=" + value_tRunJob_6);
			} else {
				paraList_tRunJob_6.add("--context_param " + key_tRunJob_6 + "=" + NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY);
			}
			
		}
		

	Object obj_tRunJob_6 = null;

	
	
		gestion_stages.controle_0_1.controle childJob_tRunJob_6 = new gestion_stages.controle_0_1.controle();
	    // pass DataSources
	    java.util.Map<String, routines.system.TalendDataSource> talendDataSources_tRunJob_6 = (java.util.Map<String, routines.system.TalendDataSource>) globalMap
	            .get(KEY_DB_DATASOURCES);
	    if (null != talendDataSources_tRunJob_6) {
	        java.util.Map<String, javax.sql.DataSource> dataSources_tRunJob_6 = new java.util.HashMap<String, javax.sql.DataSource>();
	        for (java.util.Map.Entry<String, routines.system.TalendDataSource> talendDataSourceEntry_tRunJob_6 : talendDataSources_tRunJob_6
			        .entrySet()) {
	            dataSources_tRunJob_6.put(talendDataSourceEntry_tRunJob_6.getKey(),
	                    talendDataSourceEntry_tRunJob_6.getValue().getRawDataSource());
	        }
	        childJob_tRunJob_6.setDataSources(dataSources_tRunJob_6);
	    }
		  
			childJob_tRunJob_6.parentContextMap = parentContextMap_tRunJob_6;
		  
		
		String[][] childReturn_tRunJob_6 = childJob_tRunJob_6.runJob((String[]) paraList_tRunJob_6.toArray(new String[paraList_tRunJob_6.size()]));
		
            if(childJob_tRunJob_6.getErrorCode() == null){
                globalMap.put("tRunJob_6_CHILD_RETURN_CODE", childJob_tRunJob_6.getStatus() != null && ("failure").equals(childJob_tRunJob_6.getStatus()) ? 1 : 0);
            }else{
                globalMap.put("tRunJob_6_CHILD_RETURN_CODE", childJob_tRunJob_6.getErrorCode());
            }
            if (childJob_tRunJob_6.getExceptionStackTrace() != null) {
                globalMap.put("tRunJob_6_CHILD_EXCEPTION_STACKTRACE", childJob_tRunJob_6.getExceptionStackTrace());
            }
                    errorCode = childJob_tRunJob_6.getErrorCode();
                if (childJob_tRunJob_6.getErrorCode() != null || ("failure").equals(childJob_tRunJob_6.getStatus())) {
                    java.lang.Exception ce_tRunJob_6 = childJob_tRunJob_6.getException();
                    throw new RuntimeException("Child job running failed.\n" + ((ce_tRunJob_6!=null) ? (ce_tRunJob_6.getClass().getName() + ": " + ce_tRunJob_6.getMessage()) : ""));
                }

 


	tos_count_tRunJob_6++;

/**
 * [tRunJob_6 main ] stop
 */
	
	/**
	 * [tRunJob_6 process_data_begin ] start
	 */

	

	
	
	currentComponent="tRunJob_6";

	

 



/**
 * [tRunJob_6 process_data_begin ] stop
 */
	
	/**
	 * [tRunJob_6 process_data_end ] start
	 */

	

	
	
	currentComponent="tRunJob_6";

	

 



/**
 * [tRunJob_6 process_data_end ] stop
 */
	
	/**
	 * [tRunJob_6 end ] start
	 */

	

	
	
	currentComponent="tRunJob_6";

	

 

ok_Hash.put("tRunJob_6", true);
end_Hash.put("tRunJob_6", System.currentTimeMillis());




/**
 * [tRunJob_6 end ] stop
 */
				}//end the resume

				



	
			}catch(java.lang.Exception e){	
				
				TalendException te = new TalendException(e, currentComponent, globalMap);
				
				throw te;
			}catch(java.lang.Error error){	
				
					runStat.stopThreadStat();
				
				throw error;
			}finally{
				
				try{
					
	
	/**
	 * [tRunJob_6 finally ] start
	 */

	

	
	
	currentComponent="tRunJob_6";

	

 



/**
 * [tRunJob_6 finally ] stop
 */
				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tRunJob_6_SUBPROCESS_STATE", 1);
	}
	
    public String resuming_logs_dir_path = null;
    public String resuming_checkpoint_path = null;
    public String parent_part_launcher = null;
    private String resumeEntryMethodName = null;
    private boolean globalResumeTicket = false;

    public boolean watch = false;
    // portStats is null, it means don't execute the statistics
    public Integer portStats = null;
    public int portTraces = 4334;
    public String clientHost;
    public String defaultClientHost = "localhost";
    public String contextStr = "Default";
    public boolean isDefaultContext = true;
    public String pid = "0";
    public String rootPid = null;
    public String fatherPid = null;
    public String fatherNode = null;
    public long startTime = 0;
    public boolean isChildJob = false;
    public String log4jLevel = "";
    
    private boolean enableLogStash;

    private boolean execStat = true;

    private ThreadLocal<java.util.Map<String, String>> threadLocal = new ThreadLocal<java.util.Map<String, String>>() {
        protected java.util.Map<String, String> initialValue() {
            java.util.Map<String,String> threadRunResultMap = new java.util.HashMap<String, String>();
            threadRunResultMap.put("errorCode", null);
            threadRunResultMap.put("status", "");
            return threadRunResultMap;
        };
    };


    protected PropertiesWithType context_param = new PropertiesWithType();
    public java.util.Map<String, Object> parentContextMap = new java.util.HashMap<String, Object>();

    public String status= "";
    

    public static void main(String[] args){
        final fusion fusionClass = new fusion();

        int exitCode = fusionClass.runJobInTOS(args);

        System.exit(exitCode);
    }


    public String[][] runJob(String[] args) {

        int exitCode = runJobInTOS(args);
        String[][] bufferValue = new String[][] { { Integer.toString(exitCode) } };

        return bufferValue;
    }

    public boolean hastBufferOutputComponent() {
		boolean hastBufferOutput = false;
    	
        return hastBufferOutput;
    }

    public int runJobInTOS(String[] args) {
	   	// reset status
	   	status = "";
	   	
        String lastStr = "";
        for (String arg : args) {
            if (arg.equalsIgnoreCase("--context_param")) {
                lastStr = arg;
            } else if (lastStr.equals("")) {
                evalParam(arg);
            } else {
                evalParam(lastStr + " " + arg);
                lastStr = "";
            }
        }
        enableLogStash = "true".equalsIgnoreCase(System.getProperty("audit.enabled"));

    	
    	

        if(clientHost == null) {
            clientHost = defaultClientHost;
        }

        if(pid == null || "0".equals(pid)) {
            pid = TalendString.getAsciiRandomString(6);
        }

        if (rootPid==null) {
            rootPid = pid;
        }
        if (fatherPid==null) {
            fatherPid = pid;
        }else{
            isChildJob = true;
        }

        if (portStats != null) {
            // portStats = -1; //for testing
            if (portStats < 0 || portStats > 65535) {
                // issue:10869, the portStats is invalid, so this client socket can't open
                System.err.println("The statistics socket port " + portStats + " is invalid.");
                execStat = false;
            }
        } else {
            execStat = false;
        }
        boolean inOSGi = routines.system.BundleUtils.inOSGi();

        if (inOSGi) {
            java.util.Dictionary<String, Object> jobProperties = routines.system.BundleUtils.getJobProperties(jobName);

            if (jobProperties != null && jobProperties.get("context") != null) {
                contextStr = (String)jobProperties.get("context");
            }
        }

        try {
            //call job/subjob with an existing context, like: --context=production. if without this parameter, there will use the default context instead.
            java.io.InputStream inContext = fusion.class.getClassLoader().getResourceAsStream("gestion_stages/fusion_0_1/contexts/" + contextStr + ".properties");
            if (inContext == null) {
                inContext = fusion.class.getClassLoader().getResourceAsStream("config/contexts/" + contextStr + ".properties");
            }
            if (inContext != null) {
                try {
                    //defaultProps is in order to keep the original context value
                    if(context != null && context.isEmpty()) {
	                defaultProps.load(inContext);
	                context = new ContextProperties(defaultProps);
                    }
                } finally {
                    inContext.close();
                }
            } else if (!isDefaultContext) {
                //print info and job continue to run, for case: context_param is not empty.
                System.err.println("Could not find the context " + contextStr);
            }

            if(!context_param.isEmpty()) {
                context.putAll(context_param);
				//set types for params from parentJobs
				for (Object key: context_param.keySet()){
					String context_key = key.toString();
					String context_type = context_param.getContextType(context_key);
					context.setContextType(context_key, context_type);

				}
            }
            class ContextProcessing {
                private void processContext_0() {
                        context.setContextType("annee_academique", "id_String");
                        if(context.getStringValue("annee_academique") == null) {
                            context.annee_academique = null;
                        } else {
                            context.annee_academique=(String) context.getProperty("annee_academique");
                        }
                        context.setContextType("nom_source", "id_String");
                        if(context.getStringValue("nom_source") == null) {
                            context.nom_source = null;
                        } else {
                            context.nom_source=(String) context.getProperty("nom_source");
                        }
                        context.setContextType("mysql_host", "id_String");
                        if(context.getStringValue("mysql_host") == null) {
                            context.mysql_host = null;
                        } else {
                            context.mysql_host=(String) context.getProperty("mysql_host");
                        }
                        context.setContextType("mysql_port", "id_String");
                        if(context.getStringValue("mysql_port") == null) {
                            context.mysql_port = null;
                        } else {
                            context.mysql_port=(String) context.getProperty("mysql_port");
                        }
                        context.setContextType("mysql_database", "id_String");
                        if(context.getStringValue("mysql_database") == null) {
                            context.mysql_database = null;
                        } else {
                            context.mysql_database=(String) context.getProperty("mysql_database");
                        }
                        context.setContextType("mysql_user", "id_String");
                        if(context.getStringValue("mysql_user") == null) {
                            context.mysql_user = null;
                        } else {
                            context.mysql_user=(String) context.getProperty("mysql_user");
                        }
                        context.setContextType("mysql_password", "id_String");
                        if(context.getStringValue("mysql_password") == null) {
                            context.mysql_password = null;
                        } else {
                            context.mysql_password=(String) context.getProperty("mysql_password");
                        }
                        context.setContextType("fichier_access", "id_String");
                        if(context.getStringValue("fichier_access") == null) {
                            context.fichier_access = null;
                        } else {
                            context.fichier_access=(String) context.getProperty("fichier_access");
                        }
                } 
                public void processAllContext() {
                        processContext_0();
                }
            }

            new ContextProcessing().processAllContext();
        } catch (java.io.IOException ie) {
            System.err.println("Could not load context "+contextStr);
            ie.printStackTrace();
        }

        // get context value from parent directly
        if (parentContextMap != null && !parentContextMap.isEmpty()) {if (parentContextMap.containsKey("annee_academique")) {
                context.annee_academique = (String) parentContextMap.get("annee_academique");
            }if (parentContextMap.containsKey("nom_source")) {
                context.nom_source = (String) parentContextMap.get("nom_source");
            }if (parentContextMap.containsKey("mysql_host")) {
                context.mysql_host = (String) parentContextMap.get("mysql_host");
            }if (parentContextMap.containsKey("mysql_port")) {
                context.mysql_port = (String) parentContextMap.get("mysql_port");
            }if (parentContextMap.containsKey("mysql_database")) {
                context.mysql_database = (String) parentContextMap.get("mysql_database");
            }if (parentContextMap.containsKey("mysql_user")) {
                context.mysql_user = (String) parentContextMap.get("mysql_user");
            }if (parentContextMap.containsKey("mysql_password")) {
                context.mysql_password = (String) parentContextMap.get("mysql_password");
            }if (parentContextMap.containsKey("fichier_access")) {
                context.fichier_access = (String) parentContextMap.get("fichier_access");
            }
        }

        //Resume: init the resumeUtil
        resumeEntryMethodName = ResumeUtil.getResumeEntryMethodName(resuming_checkpoint_path);
        resumeUtil = new ResumeUtil(resuming_logs_dir_path, isChildJob, rootPid);
        resumeUtil.initCommonInfo(pid, rootPid, fatherPid, projectName, jobName, contextStr, jobVersion);

		List<String> parametersToEncrypt = new java.util.ArrayList<String>();
        //Resume: jobStart
        resumeUtil.addLog("JOB_STARTED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "", "","","","",resumeUtil.convertToJsonText(context,parametersToEncrypt));

if(execStat) {
    try {
        runStat.openSocket(!isChildJob);
        runStat.setAllPID(rootPid, fatherPid, pid, jobName);
        runStat.startThreadStat(clientHost, portStats);
        runStat.updateStatOnJob(RunStat.JOBSTART, fatherNode);
    } catch (java.io.IOException ioException) {
        ioException.printStackTrace();
    }
}



	
	    java.util.concurrent.ConcurrentHashMap<Object, Object> concurrentHashMap = new java.util.concurrent.ConcurrentHashMap<Object, Object>();
	    globalMap.put("concurrentHashMap", concurrentHashMap);
	

    long startUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
    long endUsedMemory = 0;
    long end = 0;

    startTime = System.currentTimeMillis();


this.globalResumeTicket = true;//to run tPreJob





this.globalResumeTicket = false;//to run others jobs

try {
errorCode = null;tRunJob_5Process(globalMap);
if(!"failure".equals(status)) { status = "end"; }
}catch (TalendException e_tRunJob_5) {
globalMap.put("tRunJob_5_SUBPROCESS_STATE", -1);

e_tRunJob_5.printStackTrace();

}

this.globalResumeTicket = true;//to run tPostJob




        end = System.currentTimeMillis();

        if (watch) {
            System.out.println((end-startTime)+" milliseconds");
        }

        endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        if (false) {
            System.out.println((endUsedMemory - startUsedMemory) + " bytes memory increase when running : fusion");
        }



if (execStat) {
    runStat.updateStatOnJob(RunStat.JOBEND, fatherNode);
    runStat.stopThreadStat();
}
    int returnCode = 0;


    if(errorCode == null) {
         returnCode = status != null && status.equals("failure") ? 1 : 0;
    } else {
         returnCode = errorCode.intValue();
    }
    resumeUtil.addLog("JOB_ENDED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "", "","" + returnCode,"","","");

    return returnCode;

  }

    // only for OSGi env
    public void destroy() {


    }














    private java.util.Map<String, Object> getSharedConnections4REST() {
        java.util.Map<String, Object> connections = new java.util.HashMap<String, Object>();






        return connections;
    }

    private void evalParam(String arg) {
        if (arg.startsWith("--resuming_logs_dir_path")) {
            resuming_logs_dir_path = arg.substring(25);
        } else if (arg.startsWith("--resuming_checkpoint_path")) {
            resuming_checkpoint_path = arg.substring(27);
        } else if (arg.startsWith("--parent_part_launcher")) {
            parent_part_launcher = arg.substring(23);
        } else if (arg.startsWith("--watch")) {
            watch = true;
        } else if (arg.startsWith("--stat_port=")) {
            String portStatsStr = arg.substring(12);
            if (portStatsStr != null && !portStatsStr.equals("null")) {
                portStats = Integer.parseInt(portStatsStr);
            }
        } else if (arg.startsWith("--trace_port=")) {
            portTraces = Integer.parseInt(arg.substring(13));
        } else if (arg.startsWith("--client_host=")) {
            clientHost = arg.substring(14);
        } else if (arg.startsWith("--context=")) {
            contextStr = arg.substring(10);
            isDefaultContext = false;
        } else if (arg.startsWith("--father_pid=")) {
            fatherPid = arg.substring(13);
        } else if (arg.startsWith("--root_pid=")) {
            rootPid = arg.substring(11);
        } else if (arg.startsWith("--father_node=")) {
            fatherNode = arg.substring(14);
        } else if (arg.startsWith("--pid=")) {
            pid = arg.substring(6);
        } else if (arg.startsWith("--context_type")) {
            String keyValue = arg.substring(15);
			int index = -1;
            if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
                if (fatherPid==null) {
                    context_param.setContextType(keyValue.substring(0, index), replaceEscapeChars(keyValue.substring(index + 1)));
                } else { // the subjob won't escape the especial chars
                    context_param.setContextType(keyValue.substring(0, index), keyValue.substring(index + 1) );
                }

            }

		} else if (arg.startsWith("--context_param")) {
            String keyValue = arg.substring(16);
            int index = -1;
            if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
                if (fatherPid==null) {
                    context_param.put(keyValue.substring(0, index), replaceEscapeChars(keyValue.substring(index + 1)));
                } else { // the subjob won't escape the especial chars
                    context_param.put(keyValue.substring(0, index), keyValue.substring(index + 1) );
                }
            }
        } else if (arg.startsWith("--log4jLevel=")) {
            log4jLevel = arg.substring(13);
		} else if (arg.startsWith("--audit.enabled") && arg.contains("=")) {//for trunjob call
		    final int equal = arg.indexOf('=');
			final String key = arg.substring("--".length(), equal);
			System.setProperty(key, arg.substring(equal + 1));
		}
    }
    
    private static final String NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY = "<TALEND_NULL>";

    private final String[][] escapeChars = {
        {"\\\\","\\"},{"\\n","\n"},{"\\'","\'"},{"\\r","\r"},
        {"\\f","\f"},{"\\b","\b"},{"\\t","\t"}
        };
    private String replaceEscapeChars (String keyValue) {

		if (keyValue == null || ("").equals(keyValue.trim())) {
			return keyValue;
		}

		StringBuilder result = new StringBuilder();
		int currIndex = 0;
		while (currIndex < keyValue.length()) {
			int index = -1;
			// judege if the left string includes escape chars
			for (String[] strArray : escapeChars) {
				index = keyValue.indexOf(strArray[0],currIndex);
				if (index>=0) {

					result.append(keyValue.substring(currIndex, index + strArray[0].length()).replace(strArray[0], strArray[1]));
					currIndex = index + strArray[0].length();
					break;
				}
			}
			// if the left string doesn't include escape chars, append the left into the result
			if (index < 0) {
				result.append(keyValue.substring(currIndex));
				currIndex = currIndex + keyValue.length();
			}
		}

		return result.toString();
    }

    public Integer getErrorCode() {
        return errorCode;
    }


    public String getStatus() {
        return status;
    }

    ResumeUtil resumeUtil = null;
}
/************************************************************************************************
 *     156558 characters generated by Talend Open Studio for Data Integration 
 *     on the 9 août 2026 à 11:52:45 CET
 ************************************************************************************************/