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


package gestion_stages.importer_stages_0_1;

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
 * Job: importer_stages Purpose: Extrait, choisit la ligne la plus complète et charge les stages.<br>
 * Description: Extrait, choisit la ligne la plus complète et charge les stages. <br>
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status 
 */
public class importer_stages implements TalendJob {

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
			
			if(fichier_access != null){
				
					this.setProperty("fichier_access", fichier_access.toString());
				
			}
			
			if(annee_academique != null){
				
					this.setProperty("annee_academique", annee_academique.toString());
				
			}
			
			if(nom_source != null){
				
					this.setProperty("nom_source", nom_source.toString());
				
			}
			
			if(data_dir != null){
				
					this.setProperty("data_dir", data_dir.toString());
				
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

public String fichier_access;
public String getFichier_access(){
	return this.fichier_access;
}
public String annee_academique;
public String getAnnee_academique(){
	return this.annee_academique;
}
public String nom_source;
public String getNom_source(){
	return this.nom_source;
}
public String data_dir;
public String getData_dir(){
	return this.data_dir;
}
	}
	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.
	public ContextProperties getContext() {
		return this.context;
	}
	private final String jobVersion = "0.1";
	private final String jobName = "importer_stages";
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
				importer_stages.this.exception = e;
			}
		}
		if (!(e instanceof TalendException)) {
		try {
			for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
				if (m.getName().compareTo(currentComponent + "_error") == 0) {
					m.invoke(importer_stages.this, new Object[] { e , currentComponent, globalMap});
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

			public void tDBInput_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMap_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tUniqRow_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tDBOutput_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tMysqlInput_Fusion_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlInput_Fusion_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tLogRow_Resultat_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tMysqlInput_Fusion_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tLogRow_Doublons_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {
				
				end_Hash.put(errorComponent, System.currentTimeMillis());
				
				status = "failure";
				
					tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
			}
			
			public void tDBInput_1_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
			public void tMysqlInput_Fusion_onSubJobError(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap) throws TalendException {

resumeUtil.addLog("SYSTEM_LOG", "NODE:"+ errorComponent, "", Thread.currentThread().getId()+ "", "FATAL", "", exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception),"");

			}
	






public static class uniquesStruct implements routines.system.IPersistableRow<uniquesStruct> {
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_stages = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_stages = new byte[0];
	protected static final int DEFAULT_HASHCODE = 1;
    protected static final int PRIME = 31;
    protected int hashCode = DEFAULT_HASHCODE;
    public boolean hashCodeDirty = true;

    public String loopKey;



	
			    public String annee_libelle;

				public String getAnnee_libelle () {
					return this.annee_libelle;
				}
				
			    public String fichier_source;

				public String getFichier_source () {
					return this.fichier_source;
				}
				
			    public String code_sujet_source;

				public String getCode_sujet_source () {
					return this.code_sujet_source;
				}
				
			    public String sujet;

				public String getSujet () {
					return this.sujet;
				}
				
			    public String type_stage_source;

				public String getType_stage_source () {
					return this.type_stage_source;
				}
				
			    public String societe_id_source;

				public String getSociete_id_source () {
					return this.societe_id_source;
				}
				
			    public String code_date_source;

				public String getCode_date_source () {
					return this.code_date_source;
				}
				
			    public String code_encadrant_source;

				public String getCode_encadrant_source () {
					return this.code_encadrant_source;
				}
				
			    public String code_rapporteur_source;

				public String getCode_rapporteur_source () {
					return this.code_rapporteur_source;
				}
				
			    public String code_president_source;

				public String getCode_president_source () {
					return this.code_president_source;
				}
				
			    public String code_membre_source;

				public String getCode_membre_source () {
					return this.code_membre_source;
				}
				
			    public String code_encadrant2_source;

				public String getCode_encadrant2_source () {
					return this.code_encadrant2_source;
				}
				
			    public String salle_source;

				public String getSalle_source () {
					return this.salle_source;
				}
				
			    public String seance_source;

				public String getSeance_source () {
					return this.seance_source;
				}
				
			    public int score_completude;

				public int getScore_completude () {
					return this.score_completude;
				}
				


	@Override
	public int hashCode() {
		if (this.hashCodeDirty) {
			final int prime = PRIME;
			int result = DEFAULT_HASHCODE;
	
						result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
					
						result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
					
						result = prime * result + ((this.code_sujet_source == null) ? 0 : this.code_sujet_source.hashCode());
					
    		this.hashCode = result;
    		this.hashCodeDirty = false;
		}
		return this.hashCode;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass()) return false;
		final uniquesStruct other = (uniquesStruct) obj;
		
						if (this.annee_libelle == null) {
							if (other.annee_libelle != null)
								return false;
						
						} else if (!this.annee_libelle.equals(other.annee_libelle))
						
							return false;
					
						if (this.fichier_source == null) {
							if (other.fichier_source != null)
								return false;
						
						} else if (!this.fichier_source.equals(other.fichier_source))
						
							return false;
					
						if (this.code_sujet_source == null) {
							if (other.code_sujet_source != null)
								return false;
						
						} else if (!this.code_sujet_source.equals(other.code_sujet_source))
						
							return false;
					

		return true;
    }

	public void copyDataTo(uniquesStruct other) {

		other.annee_libelle = this.annee_libelle;
	            other.fichier_source = this.fichier_source;
	            other.code_sujet_source = this.code_sujet_source;
	            other.sujet = this.sujet;
	            other.type_stage_source = this.type_stage_source;
	            other.societe_id_source = this.societe_id_source;
	            other.code_date_source = this.code_date_source;
	            other.code_encadrant_source = this.code_encadrant_source;
	            other.code_rapporteur_source = this.code_rapporteur_source;
	            other.code_president_source = this.code_president_source;
	            other.code_membre_source = this.code_membre_source;
	            other.code_encadrant2_source = this.code_encadrant2_source;
	            other.salle_source = this.salle_source;
	            other.seance_source = this.seance_source;
	            other.score_completude = this.score_completude;
	            
	}

	public void copyKeysDataTo(uniquesStruct other) {

		other.annee_libelle = this.annee_libelle;
	            	other.fichier_source = this.fichier_source;
	            	other.code_sujet_source = this.code_sujet_source;
	            	
	}




	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}
	
	private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException{
		String strReturn = null;
		int length = 0;
        length = unmarshaller.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}

    private void writeString(String str, ObjectOutputStream dos) throws IOException{
		if(str == null) {
            dos.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
	    	dos.writeInt(byteArray.length);
			dos.write(byteArray);
    	}
    }
    
    private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException{
		if(str == null) {
			marshaller.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
            marshaller.writeInt(byteArray.length);
            marshaller.write(byteArray);
    	}
    }

    public void readData(ObjectInputStream dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_sujet_source = readString(dis);
					
					this.sujet = readString(dis);
					
					this.type_stage_source = readString(dis);
					
					this.societe_id_source = readString(dis);
					
					this.code_date_source = readString(dis);
					
					this.code_encadrant_source = readString(dis);
					
					this.code_rapporteur_source = readString(dis);
					
					this.code_president_source = readString(dis);
					
					this.code_membre_source = readString(dis);
					
					this.code_encadrant2_source = readString(dis);
					
					this.salle_source = readString(dis);
					
					this.seance_source = readString(dis);
					
			        this.score_completude = dis.readInt();
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_sujet_source = readString(dis);
					
					this.sujet = readString(dis);
					
					this.type_stage_source = readString(dis);
					
					this.societe_id_source = readString(dis);
					
					this.code_date_source = readString(dis);
					
					this.code_encadrant_source = readString(dis);
					
					this.code_rapporteur_source = readString(dis);
					
					this.code_president_source = readString(dis);
					
					this.code_membre_source = readString(dis);
					
					this.code_encadrant2_source = readString(dis);
					
					this.salle_source = readString(dis);
					
					this.seance_source = readString(dis);
					
			        this.score_completude = dis.readInt();
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }

    public void writeData(ObjectOutputStream dos) {
        try {

		
					// String
				
						writeString(this.annee_libelle,dos);
					
					// String
				
						writeString(this.fichier_source,dos);
					
					// String
				
						writeString(this.code_sujet_source,dos);
					
					// String
				
						writeString(this.sujet,dos);
					
					// String
				
						writeString(this.type_stage_source,dos);
					
					// String
				
						writeString(this.societe_id_source,dos);
					
					// String
				
						writeString(this.code_date_source,dos);
					
					// String
				
						writeString(this.code_encadrant_source,dos);
					
					// String
				
						writeString(this.code_rapporteur_source,dos);
					
					// String
				
						writeString(this.code_president_source,dos);
					
					// String
				
						writeString(this.code_membre_source,dos);
					
					// String
				
						writeString(this.code_encadrant2_source,dos);
					
					// String
				
						writeString(this.salle_source,dos);
					
					// String
				
						writeString(this.seance_source,dos);
					
					// int
				
		            	dos.writeInt(this.score_completude);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }
    
    public void writeData(org.jboss.marshalling.Marshaller dos) {
        try {

		
					// String
				
						writeString(this.annee_libelle,dos);
					
					// String
				
						writeString(this.fichier_source,dos);
					
					// String
				
						writeString(this.code_sujet_source,dos);
					
					// String
				
						writeString(this.sujet,dos);
					
					// String
				
						writeString(this.type_stage_source,dos);
					
					// String
				
						writeString(this.societe_id_source,dos);
					
					// String
				
						writeString(this.code_date_source,dos);
					
					// String
				
						writeString(this.code_encadrant_source,dos);
					
					// String
				
						writeString(this.code_rapporteur_source,dos);
					
					// String
				
						writeString(this.code_president_source,dos);
					
					// String
				
						writeString(this.code_membre_source,dos);
					
					// String
				
						writeString(this.code_encadrant2_source,dos);
					
					// String
				
						writeString(this.salle_source,dos);
					
					// String
				
						writeString(this.seance_source,dos);
					
					// int
				
		            	dos.writeInt(this.score_completude);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }


    public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("[");
		sb.append("annee_libelle="+annee_libelle);
		sb.append(",fichier_source="+fichier_source);
		sb.append(",code_sujet_source="+code_sujet_source);
		sb.append(",sujet="+sujet);
		sb.append(",type_stage_source="+type_stage_source);
		sb.append(",societe_id_source="+societe_id_source);
		sb.append(",code_date_source="+code_date_source);
		sb.append(",code_encadrant_source="+code_encadrant_source);
		sb.append(",code_rapporteur_source="+code_rapporteur_source);
		sb.append(",code_president_source="+code_president_source);
		sb.append(",code_membre_source="+code_membre_source);
		sb.append(",code_encadrant2_source="+code_encadrant2_source);
		sb.append(",salle_source="+salle_source);
		sb.append(",seance_source="+seance_source);
		sb.append(",score_completude="+String.valueOf(score_completude));
	    sb.append("]");

	    return sb.toString();
    }

    /**
     * Compare keys
     */
    public int compareTo(uniquesStruct other) {

		int returnValue = -1;
		
						returnValue = checkNullsAndCompare(this.annee_libelle, other.annee_libelle);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.fichier_source, other.fichier_source);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.code_sujet_source, other.code_sujet_source);
						if(returnValue != 0) {
							return returnValue;
						}

					
	    return returnValue;
    }


    private int checkNullsAndCompare(Object object1, Object object2) {
        int returnValue = 0;
		if (object1 instanceof Comparable && object2 instanceof Comparable) {
            returnValue = ((Comparable) object1).compareTo(object2);
        } else if (object1 != null && object2 != null) {
            returnValue = compareStrings(object1.toString(), object2.toString());
        } else if (object1 == null && object2 != null) {
            returnValue = 1;
        } else if (object1 != null && object2 == null) {
            returnValue = -1;
        } else {
            returnValue = 0;
        }

        return returnValue;
    }

    private int compareStrings(String string1, String string2) {
        return string1.compareTo(string2);
    }


}

public static class doublonsStruct implements routines.system.IPersistableRow<doublonsStruct> {
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_stages = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_stages = new byte[0];
	protected static final int DEFAULT_HASHCODE = 1;
    protected static final int PRIME = 31;
    protected int hashCode = DEFAULT_HASHCODE;
    public boolean hashCodeDirty = true;

    public String loopKey;



	
			    public String annee_libelle;

				public String getAnnee_libelle () {
					return this.annee_libelle;
				}
				
			    public String fichier_source;

				public String getFichier_source () {
					return this.fichier_source;
				}
				
			    public String code_sujet_source;

				public String getCode_sujet_source () {
					return this.code_sujet_source;
				}
				
			    public String sujet;

				public String getSujet () {
					return this.sujet;
				}
				
			    public String type_stage_source;

				public String getType_stage_source () {
					return this.type_stage_source;
				}
				
			    public String societe_id_source;

				public String getSociete_id_source () {
					return this.societe_id_source;
				}
				
			    public String code_date_source;

				public String getCode_date_source () {
					return this.code_date_source;
				}
				
			    public String code_encadrant_source;

				public String getCode_encadrant_source () {
					return this.code_encadrant_source;
				}
				
			    public String code_rapporteur_source;

				public String getCode_rapporteur_source () {
					return this.code_rapporteur_source;
				}
				
			    public String code_president_source;

				public String getCode_president_source () {
					return this.code_president_source;
				}
				
			    public String code_membre_source;

				public String getCode_membre_source () {
					return this.code_membre_source;
				}
				
			    public String code_encadrant2_source;

				public String getCode_encadrant2_source () {
					return this.code_encadrant2_source;
				}
				
			    public String salle_source;

				public String getSalle_source () {
					return this.salle_source;
				}
				
			    public String seance_source;

				public String getSeance_source () {
					return this.seance_source;
				}
				
			    public int score_completude;

				public int getScore_completude () {
					return this.score_completude;
				}
				


	@Override
	public int hashCode() {
		if (this.hashCodeDirty) {
			final int prime = PRIME;
			int result = DEFAULT_HASHCODE;
	
						result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
					
						result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
					
						result = prime * result + ((this.code_sujet_source == null) ? 0 : this.code_sujet_source.hashCode());
					
    		this.hashCode = result;
    		this.hashCodeDirty = false;
		}
		return this.hashCode;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass()) return false;
		final doublonsStruct other = (doublonsStruct) obj;
		
						if (this.annee_libelle == null) {
							if (other.annee_libelle != null)
								return false;
						
						} else if (!this.annee_libelle.equals(other.annee_libelle))
						
							return false;
					
						if (this.fichier_source == null) {
							if (other.fichier_source != null)
								return false;
						
						} else if (!this.fichier_source.equals(other.fichier_source))
						
							return false;
					
						if (this.code_sujet_source == null) {
							if (other.code_sujet_source != null)
								return false;
						
						} else if (!this.code_sujet_source.equals(other.code_sujet_source))
						
							return false;
					

		return true;
    }

	public void copyDataTo(doublonsStruct other) {

		other.annee_libelle = this.annee_libelle;
	            other.fichier_source = this.fichier_source;
	            other.code_sujet_source = this.code_sujet_source;
	            other.sujet = this.sujet;
	            other.type_stage_source = this.type_stage_source;
	            other.societe_id_source = this.societe_id_source;
	            other.code_date_source = this.code_date_source;
	            other.code_encadrant_source = this.code_encadrant_source;
	            other.code_rapporteur_source = this.code_rapporteur_source;
	            other.code_president_source = this.code_president_source;
	            other.code_membre_source = this.code_membre_source;
	            other.code_encadrant2_source = this.code_encadrant2_source;
	            other.salle_source = this.salle_source;
	            other.seance_source = this.seance_source;
	            other.score_completude = this.score_completude;
	            
	}

	public void copyKeysDataTo(doublonsStruct other) {

		other.annee_libelle = this.annee_libelle;
	            	other.fichier_source = this.fichier_source;
	            	other.code_sujet_source = this.code_sujet_source;
	            	
	}




	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}
	
	private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException{
		String strReturn = null;
		int length = 0;
        length = unmarshaller.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}

    private void writeString(String str, ObjectOutputStream dos) throws IOException{
		if(str == null) {
            dos.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
	    	dos.writeInt(byteArray.length);
			dos.write(byteArray);
    	}
    }
    
    private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException{
		if(str == null) {
			marshaller.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
            marshaller.writeInt(byteArray.length);
            marshaller.write(byteArray);
    	}
    }

    public void readData(ObjectInputStream dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_sujet_source = readString(dis);
					
					this.sujet = readString(dis);
					
					this.type_stage_source = readString(dis);
					
					this.societe_id_source = readString(dis);
					
					this.code_date_source = readString(dis);
					
					this.code_encadrant_source = readString(dis);
					
					this.code_rapporteur_source = readString(dis);
					
					this.code_president_source = readString(dis);
					
					this.code_membre_source = readString(dis);
					
					this.code_encadrant2_source = readString(dis);
					
					this.salle_source = readString(dis);
					
					this.seance_source = readString(dis);
					
			        this.score_completude = dis.readInt();
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_sujet_source = readString(dis);
					
					this.sujet = readString(dis);
					
					this.type_stage_source = readString(dis);
					
					this.societe_id_source = readString(dis);
					
					this.code_date_source = readString(dis);
					
					this.code_encadrant_source = readString(dis);
					
					this.code_rapporteur_source = readString(dis);
					
					this.code_president_source = readString(dis);
					
					this.code_membre_source = readString(dis);
					
					this.code_encadrant2_source = readString(dis);
					
					this.salle_source = readString(dis);
					
					this.seance_source = readString(dis);
					
			        this.score_completude = dis.readInt();
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }

    public void writeData(ObjectOutputStream dos) {
        try {

		
					// String
				
						writeString(this.annee_libelle,dos);
					
					// String
				
						writeString(this.fichier_source,dos);
					
					// String
				
						writeString(this.code_sujet_source,dos);
					
					// String
				
						writeString(this.sujet,dos);
					
					// String
				
						writeString(this.type_stage_source,dos);
					
					// String
				
						writeString(this.societe_id_source,dos);
					
					// String
				
						writeString(this.code_date_source,dos);
					
					// String
				
						writeString(this.code_encadrant_source,dos);
					
					// String
				
						writeString(this.code_rapporteur_source,dos);
					
					// String
				
						writeString(this.code_president_source,dos);
					
					// String
				
						writeString(this.code_membre_source,dos);
					
					// String
				
						writeString(this.code_encadrant2_source,dos);
					
					// String
				
						writeString(this.salle_source,dos);
					
					// String
				
						writeString(this.seance_source,dos);
					
					// int
				
		            	dos.writeInt(this.score_completude);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }
    
    public void writeData(org.jboss.marshalling.Marshaller dos) {
        try {

		
					// String
				
						writeString(this.annee_libelle,dos);
					
					// String
				
						writeString(this.fichier_source,dos);
					
					// String
				
						writeString(this.code_sujet_source,dos);
					
					// String
				
						writeString(this.sujet,dos);
					
					// String
				
						writeString(this.type_stage_source,dos);
					
					// String
				
						writeString(this.societe_id_source,dos);
					
					// String
				
						writeString(this.code_date_source,dos);
					
					// String
				
						writeString(this.code_encadrant_source,dos);
					
					// String
				
						writeString(this.code_rapporteur_source,dos);
					
					// String
				
						writeString(this.code_president_source,dos);
					
					// String
				
						writeString(this.code_membre_source,dos);
					
					// String
				
						writeString(this.code_encadrant2_source,dos);
					
					// String
				
						writeString(this.salle_source,dos);
					
					// String
				
						writeString(this.seance_source,dos);
					
					// int
				
		            	dos.writeInt(this.score_completude);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }


    public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("[");
		sb.append("annee_libelle="+annee_libelle);
		sb.append(",fichier_source="+fichier_source);
		sb.append(",code_sujet_source="+code_sujet_source);
		sb.append(",sujet="+sujet);
		sb.append(",type_stage_source="+type_stage_source);
		sb.append(",societe_id_source="+societe_id_source);
		sb.append(",code_date_source="+code_date_source);
		sb.append(",code_encadrant_source="+code_encadrant_source);
		sb.append(",code_rapporteur_source="+code_rapporteur_source);
		sb.append(",code_president_source="+code_president_source);
		sb.append(",code_membre_source="+code_membre_source);
		sb.append(",code_encadrant2_source="+code_encadrant2_source);
		sb.append(",salle_source="+salle_source);
		sb.append(",seance_source="+seance_source);
		sb.append(",score_completude="+String.valueOf(score_completude));
	    sb.append("]");

	    return sb.toString();
    }

    /**
     * Compare keys
     */
    public int compareTo(doublonsStruct other) {

		int returnValue = -1;
		
						returnValue = checkNullsAndCompare(this.annee_libelle, other.annee_libelle);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.fichier_source, other.fichier_source);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.code_sujet_source, other.code_sujet_source);
						if(returnValue != 0) {
							return returnValue;
						}

					
	    return returnValue;
    }


    private int checkNullsAndCompare(Object object1, Object object2) {
        int returnValue = 0;
		if (object1 instanceof Comparable && object2 instanceof Comparable) {
            returnValue = ((Comparable) object1).compareTo(object2);
        } else if (object1 != null && object2 != null) {
            returnValue = compareStrings(object1.toString(), object2.toString());
        } else if (object1 == null && object2 != null) {
            returnValue = 1;
        } else if (object1 != null && object2 == null) {
            returnValue = -1;
        } else {
            returnValue = 0;
        }

        return returnValue;
    }

    private int compareStrings(String string1, String string2) {
        return string1.compareTo(string2);
    }


}

public static class stage_nettoyeStruct implements routines.system.IPersistableRow<stage_nettoyeStruct> {
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_stages = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_stages = new byte[0];
	protected static final int DEFAULT_HASHCODE = 1;
    protected static final int PRIME = 31;
    protected int hashCode = DEFAULT_HASHCODE;
    public boolean hashCodeDirty = true;

    public String loopKey;



	
			    public String annee_libelle;

				public String getAnnee_libelle () {
					return this.annee_libelle;
				}
				
			    public String fichier_source;

				public String getFichier_source () {
					return this.fichier_source;
				}
				
			    public String code_sujet_source;

				public String getCode_sujet_source () {
					return this.code_sujet_source;
				}
				
			    public String sujet;

				public String getSujet () {
					return this.sujet;
				}
				
			    public String type_stage_source;

				public String getType_stage_source () {
					return this.type_stage_source;
				}
				
			    public String societe_id_source;

				public String getSociete_id_source () {
					return this.societe_id_source;
				}
				
			    public String code_date_source;

				public String getCode_date_source () {
					return this.code_date_source;
				}
				
			    public String code_encadrant_source;

				public String getCode_encadrant_source () {
					return this.code_encadrant_source;
				}
				
			    public String code_rapporteur_source;

				public String getCode_rapporteur_source () {
					return this.code_rapporteur_source;
				}
				
			    public String code_president_source;

				public String getCode_president_source () {
					return this.code_president_source;
				}
				
			    public String code_membre_source;

				public String getCode_membre_source () {
					return this.code_membre_source;
				}
				
			    public String code_encadrant2_source;

				public String getCode_encadrant2_source () {
					return this.code_encadrant2_source;
				}
				
			    public String salle_source;

				public String getSalle_source () {
					return this.salle_source;
				}
				
			    public String seance_source;

				public String getSeance_source () {
					return this.seance_source;
				}
				
			    public int score_completude;

				public int getScore_completude () {
					return this.score_completude;
				}
				


	@Override
	public int hashCode() {
		if (this.hashCodeDirty) {
			final int prime = PRIME;
			int result = DEFAULT_HASHCODE;
	
						result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
					
						result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
					
						result = prime * result + ((this.code_sujet_source == null) ? 0 : this.code_sujet_source.hashCode());
					
    		this.hashCode = result;
    		this.hashCodeDirty = false;
		}
		return this.hashCode;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null) return false;
		if (getClass() != obj.getClass()) return false;
		final stage_nettoyeStruct other = (stage_nettoyeStruct) obj;
		
						if (this.annee_libelle == null) {
							if (other.annee_libelle != null)
								return false;
						
						} else if (!this.annee_libelle.equals(other.annee_libelle))
						
							return false;
					
						if (this.fichier_source == null) {
							if (other.fichier_source != null)
								return false;
						
						} else if (!this.fichier_source.equals(other.fichier_source))
						
							return false;
					
						if (this.code_sujet_source == null) {
							if (other.code_sujet_source != null)
								return false;
						
						} else if (!this.code_sujet_source.equals(other.code_sujet_source))
						
							return false;
					

		return true;
    }

	public void copyDataTo(stage_nettoyeStruct other) {

		other.annee_libelle = this.annee_libelle;
	            other.fichier_source = this.fichier_source;
	            other.code_sujet_source = this.code_sujet_source;
	            other.sujet = this.sujet;
	            other.type_stage_source = this.type_stage_source;
	            other.societe_id_source = this.societe_id_source;
	            other.code_date_source = this.code_date_source;
	            other.code_encadrant_source = this.code_encadrant_source;
	            other.code_rapporteur_source = this.code_rapporteur_source;
	            other.code_president_source = this.code_president_source;
	            other.code_membre_source = this.code_membre_source;
	            other.code_encadrant2_source = this.code_encadrant2_source;
	            other.salle_source = this.salle_source;
	            other.seance_source = this.seance_source;
	            other.score_completude = this.score_completude;
	            
	}

	public void copyKeysDataTo(stage_nettoyeStruct other) {

		other.annee_libelle = this.annee_libelle;
	            	other.fichier_source = this.fichier_source;
	            	other.code_sujet_source = this.code_sujet_source;
	            	
	}




	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}
	
	private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException{
		String strReturn = null;
		int length = 0;
        length = unmarshaller.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}

    private void writeString(String str, ObjectOutputStream dos) throws IOException{
		if(str == null) {
            dos.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
	    	dos.writeInt(byteArray.length);
			dos.write(byteArray);
    	}
    }
    
    private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException{
		if(str == null) {
			marshaller.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
            marshaller.writeInt(byteArray.length);
            marshaller.write(byteArray);
    	}
    }

    public void readData(ObjectInputStream dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_sujet_source = readString(dis);
					
					this.sujet = readString(dis);
					
					this.type_stage_source = readString(dis);
					
					this.societe_id_source = readString(dis);
					
					this.code_date_source = readString(dis);
					
					this.code_encadrant_source = readString(dis);
					
					this.code_rapporteur_source = readString(dis);
					
					this.code_president_source = readString(dis);
					
					this.code_membre_source = readString(dis);
					
					this.code_encadrant2_source = readString(dis);
					
					this.salle_source = readString(dis);
					
					this.seance_source = readString(dis);
					
			        this.score_completude = dis.readInt();
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_sujet_source = readString(dis);
					
					this.sujet = readString(dis);
					
					this.type_stage_source = readString(dis);
					
					this.societe_id_source = readString(dis);
					
					this.code_date_source = readString(dis);
					
					this.code_encadrant_source = readString(dis);
					
					this.code_rapporteur_source = readString(dis);
					
					this.code_president_source = readString(dis);
					
					this.code_membre_source = readString(dis);
					
					this.code_encadrant2_source = readString(dis);
					
					this.salle_source = readString(dis);
					
					this.seance_source = readString(dis);
					
			        this.score_completude = dis.readInt();
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }

    public void writeData(ObjectOutputStream dos) {
        try {

		
					// String
				
						writeString(this.annee_libelle,dos);
					
					// String
				
						writeString(this.fichier_source,dos);
					
					// String
				
						writeString(this.code_sujet_source,dos);
					
					// String
				
						writeString(this.sujet,dos);
					
					// String
				
						writeString(this.type_stage_source,dos);
					
					// String
				
						writeString(this.societe_id_source,dos);
					
					// String
				
						writeString(this.code_date_source,dos);
					
					// String
				
						writeString(this.code_encadrant_source,dos);
					
					// String
				
						writeString(this.code_rapporteur_source,dos);
					
					// String
				
						writeString(this.code_president_source,dos);
					
					// String
				
						writeString(this.code_membre_source,dos);
					
					// String
				
						writeString(this.code_encadrant2_source,dos);
					
					// String
				
						writeString(this.salle_source,dos);
					
					// String
				
						writeString(this.seance_source,dos);
					
					// int
				
		            	dos.writeInt(this.score_completude);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }
    
    public void writeData(org.jboss.marshalling.Marshaller dos) {
        try {

		
					// String
				
						writeString(this.annee_libelle,dos);
					
					// String
				
						writeString(this.fichier_source,dos);
					
					// String
				
						writeString(this.code_sujet_source,dos);
					
					// String
				
						writeString(this.sujet,dos);
					
					// String
				
						writeString(this.type_stage_source,dos);
					
					// String
				
						writeString(this.societe_id_source,dos);
					
					// String
				
						writeString(this.code_date_source,dos);
					
					// String
				
						writeString(this.code_encadrant_source,dos);
					
					// String
				
						writeString(this.code_rapporteur_source,dos);
					
					// String
				
						writeString(this.code_president_source,dos);
					
					// String
				
						writeString(this.code_membre_source,dos);
					
					// String
				
						writeString(this.code_encadrant2_source,dos);
					
					// String
				
						writeString(this.salle_source,dos);
					
					// String
				
						writeString(this.seance_source,dos);
					
					// int
				
		            	dos.writeInt(this.score_completude);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }


    public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("[");
		sb.append("annee_libelle="+annee_libelle);
		sb.append(",fichier_source="+fichier_source);
		sb.append(",code_sujet_source="+code_sujet_source);
		sb.append(",sujet="+sujet);
		sb.append(",type_stage_source="+type_stage_source);
		sb.append(",societe_id_source="+societe_id_source);
		sb.append(",code_date_source="+code_date_source);
		sb.append(",code_encadrant_source="+code_encadrant_source);
		sb.append(",code_rapporteur_source="+code_rapporteur_source);
		sb.append(",code_president_source="+code_president_source);
		sb.append(",code_membre_source="+code_membre_source);
		sb.append(",code_encadrant2_source="+code_encadrant2_source);
		sb.append(",salle_source="+salle_source);
		sb.append(",seance_source="+seance_source);
		sb.append(",score_completude="+String.valueOf(score_completude));
	    sb.append("]");

	    return sb.toString();
    }

    /**
     * Compare keys
     */
    public int compareTo(stage_nettoyeStruct other) {

		int returnValue = -1;
		
						returnValue = checkNullsAndCompare(this.annee_libelle, other.annee_libelle);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.fichier_source, other.fichier_source);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.code_sujet_source, other.code_sujet_source);
						if(returnValue != 0) {
							return returnValue;
						}

					
	    return returnValue;
    }


    private int checkNullsAndCompare(Object object1, Object object2) {
        int returnValue = 0;
		if (object1 instanceof Comparable && object2 instanceof Comparable) {
            returnValue = ((Comparable) object1).compareTo(object2);
        } else if (object1 != null && object2 != null) {
            returnValue = compareStrings(object1.toString(), object2.toString());
        } else if (object1 == null && object2 != null) {
            returnValue = 1;
        } else if (object1 != null && object2 == null) {
            returnValue = -1;
        } else {
            returnValue = 0;
        }

        return returnValue;
    }

    private int compareStrings(String string1, String string2) {
        return string1.compareTo(string2);
    }


}

public static class row1Struct implements routines.system.IPersistableRow<row1Struct> {
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_stages = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_stages = new byte[0];

	
			    public String code_sujet;

				public String getCode_sujet () {
					return this.code_sujet;
				}
				
			    public Long code_encadrant;

				public Long getCode_encadrant () {
					return this.code_encadrant;
				}
				
			    public Long code_encadrant_2;

				public Long getCode_encadrant_2 () {
					return this.code_encadrant_2;
				}
				
			    public Long code_rapporteur;

				public Long getCode_rapporteur () {
					return this.code_rapporteur;
				}
				
			    public Long code_president;

				public Long getCode_president () {
					return this.code_president;
				}
				
			    public Long code_membre;

				public Long getCode_membre () {
					return this.code_membre;
				}
				
			    public String sujet;

				public String getSujet () {
					return this.sujet;
				}
				
			    public Long societe_id;

				public Long getSociete_id () {
					return this.societe_id;
				}
				
			    public Long seance;

				public Long getSeance () {
					return this.seance;
				}
				
			    public Long code_date;

				public Long getCode_date () {
					return this.code_date;
				}
				
			    public Long salle;

				public Long getSalle () {
					return this.salle;
				}
				
			    public Long type_stage;

				public Long getType_stage () {
					return this.type_stage;
				}
				
			    public Float note_stage;

				public Float getNote_stage () {
					return this.note_stage;
				}
				
			    public java.util.Date date_debut;

				public java.util.Date getDate_debut () {
					return this.date_debut;
				}
				
			    public java.util.Date date_fin;

				public java.util.Date getDate_fin () {
					return this.date_fin;
				}
				



	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}
	
	private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException{
		String strReturn = null;
		int length = 0;
        length = unmarshaller.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_stages.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_stages.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_stages = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_stages, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_stages, 0, length, utf8Charset);
		}
		return strReturn;
	}

    private void writeString(String str, ObjectOutputStream dos) throws IOException{
		if(str == null) {
            dos.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
	    	dos.writeInt(byteArray.length);
			dos.write(byteArray);
    	}
    }
    
    private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException{
		if(str == null) {
			marshaller.writeInt(-1);
		} else {
            byte[] byteArray = str.getBytes(utf8Charset);
            marshaller.writeInt(byteArray.length);
            marshaller.write(byteArray);
    	}
    }

	private java.util.Date readDate(ObjectInputStream dis) throws IOException{
		java.util.Date dateReturn = null;
        int length = 0;
        length = dis.readByte();
		if (length == -1) {
			dateReturn = null;
		} else {
	    	dateReturn = new Date(dis.readLong());
		}
		return dateReturn;
	}
	
	private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException{
		java.util.Date dateReturn = null;
        int length = 0;
        length = unmarshaller.readByte();
		if (length == -1) {
			dateReturn = null;
		} else {
	    	dateReturn = new Date(unmarshaller.readLong());
		}
		return dateReturn;
	}

    private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException{
		if(date1 == null) {
            dos.writeByte(-1);
		} else {
			dos.writeByte(0);
	    	dos.writeLong(date1.getTime());
    	}
    }
    
    private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException{
		if(date1 == null) {
			marshaller.writeByte(-1);
		} else {
			marshaller.writeByte(0);
			marshaller.writeLong(date1.getTime());
    	}
    }

    public void readData(ObjectInputStream dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.code_sujet = readString(dis);
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_encadrant = null;
           				} else {
           			    	this.code_encadrant = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_encadrant_2 = null;
           				} else {
           			    	this.code_encadrant_2 = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_rapporteur = null;
           				} else {
           			    	this.code_rapporteur = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_president = null;
           				} else {
           			    	this.code_president = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_membre = null;
           				} else {
           			    	this.code_membre = dis.readLong();
           				}
					
					this.sujet = readString(dis);
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.societe_id = null;
           				} else {
           			    	this.societe_id = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.seance = null;
           				} else {
           			    	this.seance = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_date = null;
           				} else {
           			    	this.code_date = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.salle = null;
           				} else {
           			    	this.salle = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.type_stage = null;
           				} else {
           			    	this.type_stage = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.note_stage = null;
           				} else {
           			    	this.note_stage = dis.readFloat();
           				}
					
					this.date_debut = readDate(dis);
					
					this.date_fin = readDate(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		
					this.code_sujet = readString(dis);
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_encadrant = null;
           				} else {
           			    	this.code_encadrant = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_encadrant_2 = null;
           				} else {
           			    	this.code_encadrant_2 = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_rapporteur = null;
           				} else {
           			    	this.code_rapporteur = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_president = null;
           				} else {
           			    	this.code_president = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_membre = null;
           				} else {
           			    	this.code_membre = dis.readLong();
           				}
					
					this.sujet = readString(dis);
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.societe_id = null;
           				} else {
           			    	this.societe_id = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.seance = null;
           				} else {
           			    	this.seance = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_date = null;
           				} else {
           			    	this.code_date = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.salle = null;
           				} else {
           			    	this.salle = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.type_stage = null;
           				} else {
           			    	this.type_stage = dis.readLong();
           				}
					
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.note_stage = null;
           				} else {
           			    	this.note_stage = dis.readFloat();
           				}
					
					this.date_debut = readDate(dis);
					
					this.date_fin = readDate(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }

    public void writeData(ObjectOutputStream dos) {
        try {

		
					// String
				
						writeString(this.code_sujet,dos);
					
					// Long
				
						if(this.code_encadrant == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_encadrant);
		            	}
					
					// Long
				
						if(this.code_encadrant_2 == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_encadrant_2);
		            	}
					
					// Long
				
						if(this.code_rapporteur == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_rapporteur);
		            	}
					
					// Long
				
						if(this.code_president == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_president);
		            	}
					
					// Long
				
						if(this.code_membre == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_membre);
		            	}
					
					// String
				
						writeString(this.sujet,dos);
					
					// Long
				
						if(this.societe_id == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.societe_id);
		            	}
					
					// Long
				
						if(this.seance == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.seance);
		            	}
					
					// Long
				
						if(this.code_date == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_date);
		            	}
					
					// Long
				
						if(this.salle == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.salle);
		            	}
					
					// Long
				
						if(this.type_stage == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.type_stage);
		            	}
					
					// Float
				
						if(this.note_stage == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeFloat(this.note_stage);
		            	}
					
					// java.util.Date
				
						writeDate(this.date_debut,dos);
					
					// java.util.Date
				
						writeDate(this.date_fin,dos);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }
    
    public void writeData(org.jboss.marshalling.Marshaller dos) {
        try {

		
					// String
				
						writeString(this.code_sujet,dos);
					
					// Long
				
						if(this.code_encadrant == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_encadrant);
		            	}
					
					// Long
				
						if(this.code_encadrant_2 == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_encadrant_2);
		            	}
					
					// Long
				
						if(this.code_rapporteur == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_rapporteur);
		            	}
					
					// Long
				
						if(this.code_president == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_president);
		            	}
					
					// Long
				
						if(this.code_membre == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_membre);
		            	}
					
					// String
				
						writeString(this.sujet,dos);
					
					// Long
				
						if(this.societe_id == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.societe_id);
		            	}
					
					// Long
				
						if(this.seance == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.seance);
		            	}
					
					// Long
				
						if(this.code_date == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_date);
		            	}
					
					// Long
				
						if(this.salle == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.salle);
		            	}
					
					// Long
				
						if(this.type_stage == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.type_stage);
		            	}
					
					// Float
				
						if(this.note_stage == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeFloat(this.note_stage);
		            	}
					
					// java.util.Date
				
						writeDate(this.date_debut,dos);
					
					// java.util.Date
				
						writeDate(this.date_fin,dos);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }


    public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("[");
		sb.append("code_sujet="+code_sujet);
		sb.append(",code_encadrant="+String.valueOf(code_encadrant));
		sb.append(",code_encadrant_2="+String.valueOf(code_encadrant_2));
		sb.append(",code_rapporteur="+String.valueOf(code_rapporteur));
		sb.append(",code_president="+String.valueOf(code_president));
		sb.append(",code_membre="+String.valueOf(code_membre));
		sb.append(",sujet="+sujet);
		sb.append(",societe_id="+String.valueOf(societe_id));
		sb.append(",seance="+String.valueOf(seance));
		sb.append(",code_date="+String.valueOf(code_date));
		sb.append(",salle="+String.valueOf(salle));
		sb.append(",type_stage="+String.valueOf(type_stage));
		sb.append(",note_stage="+String.valueOf(note_stage));
		sb.append(",date_debut="+String.valueOf(date_debut));
		sb.append(",date_fin="+String.valueOf(date_fin));
	    sb.append("]");

	    return sb.toString();
    }

    /**
     * Compare keys
     */
    public int compareTo(row1Struct other) {

		int returnValue = -1;
		
	    return returnValue;
    }


    private int checkNullsAndCompare(Object object1, Object object2) {
        int returnValue = 0;
		if (object1 instanceof Comparable && object2 instanceof Comparable) {
            returnValue = ((Comparable) object1).compareTo(object2);
        } else if (object1 != null && object2 != null) {
            returnValue = compareStrings(object1.toString(), object2.toString());
        } else if (object1 == null && object2 != null) {
            returnValue = 1;
        } else if (object1 != null && object2 == null) {
            returnValue = -1;
        } else {
            returnValue = 0;
        }

        return returnValue;
    }

    private int compareStrings(String string1, String string2) {
        return string1.compareTo(string2);
    }


}
public void tDBInput_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tDBInput_1_SUBPROCESS_STATE", 0);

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



		row1Struct row1 = new row1Struct();
stage_nettoyeStruct stage_nettoye = new stage_nettoyeStruct();
uniquesStruct uniques = new uniquesStruct();
doublonsStruct doublons = new doublonsStruct();






	
	/**
	 * [tDBOutput_1 begin ] start
	 */

	

	
		
		ok_Hash.put("tDBOutput_1", false);
		start_Hash.put("tDBOutput_1", System.currentTimeMillis());
		
	
	currentComponent="tDBOutput_1";

	
					if(execStat) {
						runStat.updateStatOnConnection(resourceMap,iterateId,0,0,"uniques");
					}
				
		int tos_count_tDBOutput_1 = 0;
		





        int updateKeyCount_tDBOutput_1 = 3;
        if(updateKeyCount_tDBOutput_1 < 1) {
            throw new RuntimeException("For update, Schema must have a key");
        } else if (updateKeyCount_tDBOutput_1 == 15 && true) {
                    System.err.println("For update, every Schema column can not be a key");
        }

int nb_line_tDBOutput_1 = 0;
int nb_line_update_tDBOutput_1 = 0;
int nb_line_inserted_tDBOutput_1 = 0;
int nb_line_deleted_tDBOutput_1 = 0;
int nb_line_rejected_tDBOutput_1 = 0;

int deletedCount_tDBOutput_1=0;
int updatedCount_tDBOutput_1=0;
int insertedCount_tDBOutput_1=0;
int rowsToCommitCount_tDBOutput_1=0;
int rejectedCount_tDBOutput_1=0;

String tableName_tDBOutput_1 = "stg_manuel_stage";
boolean whetherReject_tDBOutput_1 = false;

java.util.Calendar calendar_tDBOutput_1 = java.util.Calendar.getInstance();
calendar_tDBOutput_1.set(1, 0, 1, 0, 0, 0);
long year1_tDBOutput_1 = calendar_tDBOutput_1.getTime().getTime();
calendar_tDBOutput_1.set(10000, 0, 1, 0, 0, 0);
long year10000_tDBOutput_1 = calendar_tDBOutput_1.getTime().getTime();
long date_tDBOutput_1;

java.sql.Connection conn_tDBOutput_1 = null;
		
        String properties_tDBOutput_1 = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        if (properties_tDBOutput_1 == null || properties_tDBOutput_1.trim().length() == 0) {
            properties_tDBOutput_1 = "rewriteBatchedStatements=true&allowLoadLocalInfile=true";
        }else {
            if (!properties_tDBOutput_1.contains("rewriteBatchedStatements=")) {
                properties_tDBOutput_1 += "&rewriteBatchedStatements=true";
            }

            if (!properties_tDBOutput_1.contains("allowLoadLocalInfile=")) {
                properties_tDBOutput_1 += "&allowLoadLocalInfile=true";
            }
        }

        String url_tDBOutput_1 = "jdbc:mysql://" + "127.0.0.1" + ":" + "3306" + "/" + "gestion_stages" + "?" + properties_tDBOutput_1;
		
		String driverClass_tDBOutput_1 = "com.mysql.cj.jdbc.Driver";
		
		String dbUser_tDBOutput_1 = "root";
		

		 
	final String decryptedPassword_tDBOutput_1 = routines.system.PasswordEncryptUtil.decryptPassword("enc:routine.encryption.key.v1:b2FZzvGKKjDlp2JCAajGrVD+vnCxN2jaHBhJMEt3q2btmZ/bH3jYlLck+rc=");

		String dbPwd_tDBOutput_1 = decryptedPassword_tDBOutput_1;
		java.lang.Class.forName(driverClass_tDBOutput_1);
		
		conn_tDBOutput_1 = java.sql.DriverManager.getConnection(url_tDBOutput_1, dbUser_tDBOutput_1, dbPwd_tDBOutput_1);
		
	
	resourceMap.put("conn_tDBOutput_1", conn_tDBOutput_1);
        conn_tDBOutput_1.setAutoCommit(false);
        int commitEvery_tDBOutput_1 = 1000;
        int commitCounter_tDBOutput_1 = 0;

int count_tDBOutput_1=0;
    	
	    java.sql.PreparedStatement pstmt_tDBOutput_1 = conn_tDBOutput_1.prepareStatement("SELECT COUNT(1) FROM `" + "stg_manuel_stage" + "` WHERE `annee_libelle` = ? AND `fichier_source` = ? AND `code_sujet_source` = ?");
	    resourceMap.put("pstmt_tDBOutput_1", pstmt_tDBOutput_1);
	    String insert_tDBOutput_1 = "INSERT INTO `" + "stg_manuel_stage" + "` (`annee_libelle`,`fichier_source`,`code_sujet_source`,`sujet`,`type_stage_source`,`societe_id_source`,`code_date_source`,`code_encadrant_source`,`code_rapporteur_source`,`code_president_source`,`code_membre_source`,`code_encadrant2_source`,`salle_source`,`seance_source`,`score_completude`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	        
	    java.sql.PreparedStatement pstmtInsert_tDBOutput_1 = conn_tDBOutput_1.prepareStatement(insert_tDBOutput_1);
	    resourceMap.put("pstmtInsert_tDBOutput_1", pstmtInsert_tDBOutput_1);
	    String update_tDBOutput_1 = "UPDATE `" + "stg_manuel_stage" + "` SET `sujet` = ?,`type_stage_source` = ?,`societe_id_source` = ?,`code_date_source` = ?,`code_encadrant_source` = ?,`code_rapporteur_source` = ?,`code_president_source` = ?,`code_membre_source` = ?,`code_encadrant2_source` = ?,`salle_source` = ?,`seance_source` = ?,`score_completude` = ? WHERE `annee_libelle` = ? AND `fichier_source` = ? AND `code_sujet_source` = ?";
	    
	    java.sql.PreparedStatement pstmtUpdate_tDBOutput_1 = conn_tDBOutput_1.prepareStatement(update_tDBOutput_1);
	    resourceMap.put("pstmtUpdate_tDBOutput_1", pstmtUpdate_tDBOutput_1);
	    

 



/**
 * [tDBOutput_1 begin ] stop
 */




	
	/**
	 * [tLogRow_Doublons begin ] start
	 */

	

	
		
		ok_Hash.put("tLogRow_Doublons", false);
		start_Hash.put("tLogRow_Doublons", System.currentTimeMillis());
		
	
	currentComponent="tLogRow_Doublons";

	
					if(execStat) {
						runStat.updateStatOnConnection(resourceMap,iterateId,0,0,"doublons");
					}
				
		int tos_count_tLogRow_Doublons = 0;
		

	///////////////////////
	
		final String OUTPUT_FIELD_SEPARATOR_tLogRow_Doublons = "|";
		java.io.PrintStream consoleOut_tLogRow_Doublons = null;
                    
                    
                StringBuilder sbHeader_tLogRow_Doublons = new StringBuilder();
				
				sbHeader_tLogRow_Doublons.append("annee_libelle");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("fichier_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("code_sujet_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("sujet");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("type_stage_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("societe_id_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("code_date_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("code_encadrant_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("code_rapporteur_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("code_president_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("code_membre_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("code_encadrant2_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("salle_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("seance_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("score_completude");
				
                   
                    if (globalMap.get("tLogRow_CONSOLE")!=null)
                    {
                    	consoleOut_tLogRow_Doublons = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
                    }
                    else
                    {
                    	consoleOut_tLogRow_Doublons = new java.io.PrintStream(new java.io.BufferedOutputStream(System.out));
                    	globalMap.put("tLogRow_CONSOLE",consoleOut_tLogRow_Doublons);
                    }
                    consoleOut_tLogRow_Doublons.println(sbHeader_tLogRow_Doublons.toString());
                    consoleOut_tLogRow_Doublons.flush();
                    	

 		StringBuilder strBuffer_tLogRow_Doublons = null;
		int nb_line_tLogRow_Doublons = 0;
///////////////////////    			



 



/**
 * [tLogRow_Doublons begin ] stop
 */



	
	/**
	 * [tUniqRow_1 begin ] start
	 */

	

	
		
		ok_Hash.put("tUniqRow_1", false);
		start_Hash.put("tUniqRow_1", System.currentTimeMillis());
		
	
	currentComponent="tUniqRow_1";

	
					if(execStat) {
						runStat.updateStatOnConnection(resourceMap,iterateId,0,0,"stage_nettoye");
					}
				
		int tos_count_tUniqRow_1 = 0;
		

	
		class KeyStruct_tUniqRow_1 {
	
			private static final int DEFAULT_HASHCODE = 1;
		    private static final int PRIME = 31;
		    private int hashCode = DEFAULT_HASHCODE;
		    public boolean hashCodeDirty = true;
	
	        
					String annee_libelle;
					String fichier_source;
					String code_sujet_source;        
	        
		    @Override
			public int hashCode() {
				if (this.hashCodeDirty) {
					final int prime = PRIME;
					int result = DEFAULT_HASHCODE;
			
								result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
								
								result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
								
								result = prime * result + ((this.code_sujet_source == null) ? 0 : this.code_sujet_source.hashCode());
								
		    		this.hashCode = result;
		    		this.hashCodeDirty = false;		
				}
				return this.hashCode;
			}
			
			@Override
			public boolean equals(Object obj) {
				if (this == obj) return true;
				if (obj == null) return false;
				if (getClass() != obj.getClass()) return false;
				final KeyStruct_tUniqRow_1 other = (KeyStruct_tUniqRow_1) obj;
				
									if (this.annee_libelle == null) {
										if (other.annee_libelle != null) 
											return false;
								
									} else if (!this.annee_libelle.equals(other.annee_libelle))
								 
										return false;
								
									if (this.fichier_source == null) {
										if (other.fichier_source != null) 
											return false;
								
									} else if (!this.fichier_source.equals(other.fichier_source))
								 
										return false;
								
									if (this.code_sujet_source == null) {
										if (other.code_sujet_source != null) 
											return false;
								
									} else if (!this.code_sujet_source.equals(other.code_sujet_source))
								 
										return false;
								
				
				return true;
			}
	  
	        
		}

	
int nb_uniques_tUniqRow_1 = 0;
int nb_duplicates_tUniqRow_1 = 0;
KeyStruct_tUniqRow_1 finder_tUniqRow_1 = new KeyStruct_tUniqRow_1();
java.util.Set<KeyStruct_tUniqRow_1> keystUniqRow_1 = new java.util.HashSet<KeyStruct_tUniqRow_1>(); 

 



/**
 * [tUniqRow_1 begin ] stop
 */



	
	/**
	 * [tMap_1 begin ] start
	 */

	

	
		
		ok_Hash.put("tMap_1", false);
		start_Hash.put("tMap_1", System.currentTimeMillis());
		
	
	currentComponent="tMap_1";

	
					if(execStat) {
						runStat.updateStatOnConnection(resourceMap,iterateId,0,0,"row1");
					}
				
		int tos_count_tMap_1 = 0;
		




// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
class  Var__tMap_1__Struct  {
}
Var__tMap_1__Struct Var__tMap_1 = new Var__tMap_1__Struct();
// ###############################

// ###############################
// # Outputs initialization
stage_nettoyeStruct stage_nettoye_tmp = new stage_nettoyeStruct();
// ###############################

        
        



        









 



/**
 * [tMap_1 begin ] stop
 */



	
	/**
	 * [tDBInput_1 begin ] start
	 */

	

	
		
		ok_Hash.put("tDBInput_1", false);
		start_Hash.put("tDBInput_1", System.currentTimeMillis());
		
	
	currentComponent="tDBInput_1";

	
		int tos_count_tDBInput_1 = 0;
		
	
    
	
		    int nb_line_tDBInput_1 = 0;
		    java.sql.Connection conn_tDBInput_1 = null;
			String driverClass_tDBInput_1 = "net.ucanaccess.jdbc.UcanaccessDriver";
			java.lang.Class.forName(driverClass_tDBInput_1);
			
			String url_tDBInput_1 = "jdbc:ucanaccess://" + context.fichier_access + ";jackcessOpener=org.talend.ucanaccess.encrypt.CryptCodecOpener;singleConnection=true";
	        String dbUser_tDBInput_1 = "";
	        
    		
    		
    		 
	final String decryptedPassword_tDBInput_1 = routines.system.PasswordEncryptUtil.decryptPassword("enc:routine.encryption.key.v1:k5pyJ1e4ANqTuGwUVnZQvPjxslRdyWe7e3x5lQ==");
		   	
	        String dbPwd_tDBInput_1 = decryptedPassword_tDBInput_1;
	        
			conn_tDBInput_1 = java.sql.DriverManager.getConnection(url_tDBInput_1,dbUser_tDBInput_1,dbPwd_tDBInput_1);
		    
			java.sql.Statement stmt_tDBInput_1 = conn_tDBInput_1.createStatement();

		    String dbquery_tDBInput_1 = "SELECT [codeSujet] AS code_sujet, [code enseignat] AS code_encadrant, [enseignant_encad_2] AS code_encadrant_2, [code_e"
+"nseignant_r] AS code_rapporteur, [code Président] AS code_president, [codeMembre] AS code_membre, [Sujet] AS sujet, [soc"
+"_ID] AS societe_id, [Séance] AS seance, [Date] AS code_date, [Salle] AS salle, [type_stage] AS type_stage, [notestage] A"
+"S note_stage, [stage_dateDeb] AS date_debut, [stage_dateFin] AS date_fin FROM [T400-Stage] WHERE [codeSujet] IS NOT NULL"
+" ORDER BY [codeSujet], (IIf([Sujet] Is Null,0,1)+IIf([Date] Is Null,0,1)+IIf([code_enseignant_r] Is Null,0,1)+IIf([code "
+"Président] Is Null,0,1)+IIf([codeMembre] Is Null,0,1)+IIf([notestage] Is Null,0,1)+IIf([stage_dateDeb] Is Null,0,1)+IIf("
+"[stage_dateFin] Is Null,0,1)) DESC";
		    

            	globalMap.put("tDBInput_1_QUERY",dbquery_tDBInput_1);
		    java.sql.ResultSet rs_tDBInput_1 = null;

		    try {
		    	rs_tDBInput_1 = stmt_tDBInput_1.executeQuery(dbquery_tDBInput_1);
		    	java.sql.ResultSetMetaData rsmd_tDBInput_1 = rs_tDBInput_1.getMetaData();
		    	int colQtyInRs_tDBInput_1 = rsmd_tDBInput_1.getColumnCount();

		    String tmpContent_tDBInput_1 = null;
		    
		    
		    while (rs_tDBInput_1.next()) {
		        nb_line_tDBInput_1++;
		        
							if(colQtyInRs_tDBInput_1 < 1) {
								row1.code_sujet = null;
							} else {
	                         		
        	row1.code_sujet = routines.system.JDBCUtil.getString(rs_tDBInput_1, 1, false);
		                    }
							if(colQtyInRs_tDBInput_1 < 2) {
								row1.code_encadrant = null;
							} else {
		                          
            row1.code_encadrant = rs_tDBInput_1.getLong(2);
            if(rs_tDBInput_1.wasNull()){
                    row1.code_encadrant = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 3) {
								row1.code_encadrant_2 = null;
							} else {
		                          
            row1.code_encadrant_2 = rs_tDBInput_1.getLong(3);
            if(rs_tDBInput_1.wasNull()){
                    row1.code_encadrant_2 = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 4) {
								row1.code_rapporteur = null;
							} else {
		                          
            row1.code_rapporteur = rs_tDBInput_1.getLong(4);
            if(rs_tDBInput_1.wasNull()){
                    row1.code_rapporteur = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 5) {
								row1.code_president = null;
							} else {
		                          
            row1.code_president = rs_tDBInput_1.getLong(5);
            if(rs_tDBInput_1.wasNull()){
                    row1.code_president = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 6) {
								row1.code_membre = null;
							} else {
		                          
            row1.code_membre = rs_tDBInput_1.getLong(6);
            if(rs_tDBInput_1.wasNull()){
                    row1.code_membre = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 7) {
								row1.sujet = null;
							} else {
	                         		
        	row1.sujet = routines.system.JDBCUtil.getString(rs_tDBInput_1, 7, false);
		                    }
							if(colQtyInRs_tDBInput_1 < 8) {
								row1.societe_id = null;
							} else {
		                          
            row1.societe_id = rs_tDBInput_1.getLong(8);
            if(rs_tDBInput_1.wasNull()){
                    row1.societe_id = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 9) {
								row1.seance = null;
							} else {
		                          
            row1.seance = rs_tDBInput_1.getLong(9);
            if(rs_tDBInput_1.wasNull()){
                    row1.seance = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 10) {
								row1.code_date = null;
							} else {
		                          
            row1.code_date = rs_tDBInput_1.getLong(10);
            if(rs_tDBInput_1.wasNull()){
                    row1.code_date = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 11) {
								row1.salle = null;
							} else {
		                          
            row1.salle = rs_tDBInput_1.getLong(11);
            if(rs_tDBInput_1.wasNull()){
                    row1.salle = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 12) {
								row1.type_stage = null;
							} else {
		                          
            row1.type_stage = rs_tDBInput_1.getLong(12);
            if(rs_tDBInput_1.wasNull()){
                    row1.type_stage = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 13) {
								row1.note_stage = null;
							} else {
		                          
            row1.note_stage = rs_tDBInput_1.getFloat(13);
            if(rs_tDBInput_1.wasNull()){
                    row1.note_stage = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 14) {
								row1.date_debut = null;
							} else {
										
            java.sql.Timestamp timestamp_tDBInput_1 = rs_tDBInput_1.getTimestamp(14);
            if(timestamp_tDBInput_1 != null) {
                row1.date_debut = new java.util.Date(timestamp_tDBInput_1.getTime());
            } else {
                row1.date_debut =  null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 15) {
								row1.date_fin = null;
							} else {
										
            java.sql.Timestamp timestamp_tDBInput_1 = rs_tDBInput_1.getTimestamp(15);
            if(timestamp_tDBInput_1 != null) {
                row1.date_fin = new java.util.Date(timestamp_tDBInput_1.getTime());
            } else {
                row1.date_fin =  null;
            }
		                    }
					


 



/**
 * [tDBInput_1 begin ] stop
 */
	
	/**
	 * [tDBInput_1 main ] start
	 */

	

	
	
	currentComponent="tDBInput_1";

	

 


	tos_count_tDBInput_1++;

/**
 * [tDBInput_1 main ] stop
 */
	
	/**
	 * [tDBInput_1 process_data_begin ] start
	 */

	

	
	
	currentComponent="tDBInput_1";

	

 



/**
 * [tDBInput_1 process_data_begin ] stop
 */

	
	/**
	 * [tMap_1 main ] start
	 */

	

	
	
	currentComponent="tMap_1";

	
					if(execStat){
						runStat.updateStatOnConnection(iterateId,1,1
						
							,"row1"
						
						);
					}
					

		
		
		boolean hasCasePrimitiveKeyWithNull_tMap_1 = false;
		

        // ###############################
        // # Input tables (lookups)
		  boolean rejectedInnerJoin_tMap_1 = false;
		  boolean mainRowRejected_tMap_1 = false;
            				    								  
		// ###############################
        { // start of Var scope
        
	        // ###############################
        	// # Vars tables
        
Var__tMap_1__Struct Var = Var__tMap_1;// ###############################
        // ###############################
        // # Output tables

stage_nettoye = null;


// # Output table : 'stage_nettoye'
stage_nettoye_tmp.annee_libelle = ProjetStages.annee(context.fichier_access, context.annee_academique);
stage_nettoye_tmp.fichier_source = ProjetStages.nomFichier(context.fichier_access, context.nom_source);
stage_nettoye_tmp.code_sujet_source = row1.code_sujet == null ? null : row1.code_sujet.trim();
stage_nettoye_tmp.sujet = row1.sujet == null ? null : row1.sujet.trim();
stage_nettoye_tmp.type_stage_source = row1.type_stage == null ? null : String.valueOf(row1.type_stage);
stage_nettoye_tmp.societe_id_source = row1.societe_id == null ? null : String.valueOf(row1.societe_id);
stage_nettoye_tmp.code_date_source = row1.code_date == null ? null : String.valueOf(row1.code_date);
stage_nettoye_tmp.code_encadrant_source = row1.code_encadrant == null ? null : String.valueOf(row1.code_encadrant);
stage_nettoye_tmp.code_rapporteur_source = row1.code_rapporteur == null ? null : String.valueOf(row1.code_rapporteur);
stage_nettoye_tmp.code_president_source = row1.code_president == null ? null : String.valueOf(row1.code_president);
stage_nettoye_tmp.code_membre_source = row1.code_membre == null ? null : String.valueOf(row1.code_membre);
stage_nettoye_tmp.code_encadrant2_source = row1.code_encadrant_2 == null ? null : String.valueOf(row1.code_encadrant_2);
stage_nettoye_tmp.salle_source = row1.salle == null ? null : String.valueOf(row1.salle);
stage_nettoye_tmp.seance_source = row1.seance == null ? null : String.valueOf(row1.seance);
stage_nettoye_tmp.score_completude = ProjetStages.score(row1.sujet,row1.type_stage,row1.societe_id,row1.code_date,row1.code_encadrant,row1.code_rapporteur,row1.code_president,row1.code_membre,row1.code_encadrant_2,row1.salle,row1.seance,row1.note_stage,row1.date_debut,row1.date_fin);
stage_nettoye = stage_nettoye_tmp;
// ###############################

} // end of Var scope

rejectedInnerJoin_tMap_1 = false;










 


	tos_count_tMap_1++;

/**
 * [tMap_1 main ] stop
 */
	
	/**
	 * [tMap_1 process_data_begin ] start
	 */

	

	
	
	currentComponent="tMap_1";

	

 



/**
 * [tMap_1 process_data_begin ] stop
 */
// Start of branch "stage_nettoye"
if(stage_nettoye != null) { 



	
	/**
	 * [tUniqRow_1 main ] start
	 */

	

	
	
	currentComponent="tUniqRow_1";

	
					if(execStat){
						runStat.updateStatOnConnection(iterateId,1,1
						
							,"stage_nettoye"
						
						);
					}
					
doublons = null;			uniques = null;			
if(stage_nettoye.annee_libelle == null){
	finder_tUniqRow_1.annee_libelle = null;
}else{
	finder_tUniqRow_1.annee_libelle = stage_nettoye.annee_libelle.toLowerCase();
}
if(stage_nettoye.fichier_source == null){
	finder_tUniqRow_1.fichier_source = null;
}else{
	finder_tUniqRow_1.fichier_source = stage_nettoye.fichier_source.toLowerCase();
}
if(stage_nettoye.code_sujet_source == null){
	finder_tUniqRow_1.code_sujet_source = null;
}else{
	finder_tUniqRow_1.code_sujet_source = stage_nettoye.code_sujet_source.toLowerCase();
}	
finder_tUniqRow_1.hashCodeDirty = true;
if (!keystUniqRow_1.contains(finder_tUniqRow_1)) {
		KeyStruct_tUniqRow_1 new_tUniqRow_1 = new KeyStruct_tUniqRow_1();

		
if(stage_nettoye.annee_libelle == null){
	new_tUniqRow_1.annee_libelle = null;
}else{
	new_tUniqRow_1.annee_libelle = stage_nettoye.annee_libelle.toLowerCase();
}
if(stage_nettoye.fichier_source == null){
	new_tUniqRow_1.fichier_source = null;
}else{
	new_tUniqRow_1.fichier_source = stage_nettoye.fichier_source.toLowerCase();
}
if(stage_nettoye.code_sujet_source == null){
	new_tUniqRow_1.code_sujet_source = null;
}else{
	new_tUniqRow_1.code_sujet_source = stage_nettoye.code_sujet_source.toLowerCase();
}
		
		keystUniqRow_1.add(new_tUniqRow_1);if(uniques == null){ 
	
	uniques = new uniquesStruct();
}uniques.annee_libelle = stage_nettoye.annee_libelle;			uniques.fichier_source = stage_nettoye.fichier_source;			uniques.code_sujet_source = stage_nettoye.code_sujet_source;			uniques.sujet = stage_nettoye.sujet;			uniques.type_stage_source = stage_nettoye.type_stage_source;			uniques.societe_id_source = stage_nettoye.societe_id_source;			uniques.code_date_source = stage_nettoye.code_date_source;			uniques.code_encadrant_source = stage_nettoye.code_encadrant_source;			uniques.code_rapporteur_source = stage_nettoye.code_rapporteur_source;			uniques.code_president_source = stage_nettoye.code_president_source;			uniques.code_membre_source = stage_nettoye.code_membre_source;			uniques.code_encadrant2_source = stage_nettoye.code_encadrant2_source;			uniques.salle_source = stage_nettoye.salle_source;			uniques.seance_source = stage_nettoye.seance_source;			uniques.score_completude = stage_nettoye.score_completude;					
		nb_uniques_tUniqRow_1++;
	} else {
if(doublons == null){ 
	
	doublons = new doublonsStruct();
}				doublons.annee_libelle = stage_nettoye.annee_libelle;			doublons.fichier_source = stage_nettoye.fichier_source;			doublons.code_sujet_source = stage_nettoye.code_sujet_source;			doublons.sujet = stage_nettoye.sujet;			doublons.type_stage_source = stage_nettoye.type_stage_source;			doublons.societe_id_source = stage_nettoye.societe_id_source;			doublons.code_date_source = stage_nettoye.code_date_source;			doublons.code_encadrant_source = stage_nettoye.code_encadrant_source;			doublons.code_rapporteur_source = stage_nettoye.code_rapporteur_source;			doublons.code_president_source = stage_nettoye.code_president_source;			doublons.code_membre_source = stage_nettoye.code_membre_source;			doublons.code_encadrant2_source = stage_nettoye.code_encadrant2_source;			doublons.salle_source = stage_nettoye.salle_source;			doublons.seance_source = stage_nettoye.seance_source;			doublons.score_completude = stage_nettoye.score_completude;			
	  nb_duplicates_tUniqRow_1++;
	}

 


	tos_count_tUniqRow_1++;

/**
 * [tUniqRow_1 main ] stop
 */
	
	/**
	 * [tUniqRow_1 process_data_begin ] start
	 */

	

	
	
	currentComponent="tUniqRow_1";

	

 



/**
 * [tUniqRow_1 process_data_begin ] stop
 */
// Start of branch "uniques"
if(uniques != null) { 



	
	/**
	 * [tDBOutput_1 main ] start
	 */

	

	
	
	currentComponent="tDBOutput_1";

	
					if(execStat){
						runStat.updateStatOnConnection(iterateId,1,1
						
							,"uniques"
						
						);
					}
					



        whetherReject_tDBOutput_1 = false;
                    if(uniques.annee_libelle == null) {
pstmt_tDBOutput_1.setNull(1, java.sql.Types.VARCHAR);
} else {pstmt_tDBOutput_1.setString(1, uniques.annee_libelle);
}

                    if(uniques.fichier_source == null) {
pstmt_tDBOutput_1.setNull(2, java.sql.Types.VARCHAR);
} else {pstmt_tDBOutput_1.setString(2, uniques.fichier_source);
}

                    if(uniques.code_sujet_source == null) {
pstmt_tDBOutput_1.setNull(3, java.sql.Types.VARCHAR);
} else {pstmt_tDBOutput_1.setString(3, uniques.code_sujet_source);
}

            int checkCount_tDBOutput_1 = -1;
            try (java.sql.ResultSet rs_tDBOutput_1 = pstmt_tDBOutput_1.executeQuery()) {
                while(rs_tDBOutput_1.next()) {
                    checkCount_tDBOutput_1 = rs_tDBOutput_1.getInt(1);
                }
            }
            if(checkCount_tDBOutput_1 > 0) {
                        if(uniques.sujet == null) {
pstmtUpdate_tDBOutput_1.setNull(1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(1, uniques.sujet);
}

                        if(uniques.type_stage_source == null) {
pstmtUpdate_tDBOutput_1.setNull(2, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(2, uniques.type_stage_source);
}

                        if(uniques.societe_id_source == null) {
pstmtUpdate_tDBOutput_1.setNull(3, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(3, uniques.societe_id_source);
}

                        if(uniques.code_date_source == null) {
pstmtUpdate_tDBOutput_1.setNull(4, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(4, uniques.code_date_source);
}

                        if(uniques.code_encadrant_source == null) {
pstmtUpdate_tDBOutput_1.setNull(5, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(5, uniques.code_encadrant_source);
}

                        if(uniques.code_rapporteur_source == null) {
pstmtUpdate_tDBOutput_1.setNull(6, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(6, uniques.code_rapporteur_source);
}

                        if(uniques.code_president_source == null) {
pstmtUpdate_tDBOutput_1.setNull(7, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(7, uniques.code_president_source);
}

                        if(uniques.code_membre_source == null) {
pstmtUpdate_tDBOutput_1.setNull(8, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(8, uniques.code_membre_source);
}

                        if(uniques.code_encadrant2_source == null) {
pstmtUpdate_tDBOutput_1.setNull(9, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(9, uniques.code_encadrant2_source);
}

                        if(uniques.salle_source == null) {
pstmtUpdate_tDBOutput_1.setNull(10, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(10, uniques.salle_source);
}

                        if(uniques.seance_source == null) {
pstmtUpdate_tDBOutput_1.setNull(11, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(11, uniques.seance_source);
}

                        pstmtUpdate_tDBOutput_1.setInt(12, uniques.score_completude);

                        if(uniques.annee_libelle == null) {
pstmtUpdate_tDBOutput_1.setNull(13 + count_tDBOutput_1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(13 + count_tDBOutput_1, uniques.annee_libelle);
}

                        if(uniques.fichier_source == null) {
pstmtUpdate_tDBOutput_1.setNull(14 + count_tDBOutput_1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(14 + count_tDBOutput_1, uniques.fichier_source);
}

                        if(uniques.code_sujet_source == null) {
pstmtUpdate_tDBOutput_1.setNull(15 + count_tDBOutput_1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(15 + count_tDBOutput_1, uniques.code_sujet_source);
}

                try {
                    int processedCount_tDBOutput_1 = pstmtUpdate_tDBOutput_1.executeUpdate();
                    updatedCount_tDBOutput_1 += processedCount_tDBOutput_1;
                    rowsToCommitCount_tDBOutput_1 += processedCount_tDBOutput_1;
                    nb_line_tDBOutput_1++;
                } catch(java.lang.Exception e) {
globalMap.put("tDBOutput_1_ERROR_MESSAGE",e.getMessage());
                    whetherReject_tDBOutput_1 = true;
                        throw(e);
                }
            } else {
                        if(uniques.annee_libelle == null) {
pstmtInsert_tDBOutput_1.setNull(1, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(1, uniques.annee_libelle);
}

                        if(uniques.fichier_source == null) {
pstmtInsert_tDBOutput_1.setNull(2, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(2, uniques.fichier_source);
}

                        if(uniques.code_sujet_source == null) {
pstmtInsert_tDBOutput_1.setNull(3, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(3, uniques.code_sujet_source);
}

                        if(uniques.sujet == null) {
pstmtInsert_tDBOutput_1.setNull(4, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(4, uniques.sujet);
}

                        if(uniques.type_stage_source == null) {
pstmtInsert_tDBOutput_1.setNull(5, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(5, uniques.type_stage_source);
}

                        if(uniques.societe_id_source == null) {
pstmtInsert_tDBOutput_1.setNull(6, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(6, uniques.societe_id_source);
}

                        if(uniques.code_date_source == null) {
pstmtInsert_tDBOutput_1.setNull(7, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(7, uniques.code_date_source);
}

                        if(uniques.code_encadrant_source == null) {
pstmtInsert_tDBOutput_1.setNull(8, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(8, uniques.code_encadrant_source);
}

                        if(uniques.code_rapporteur_source == null) {
pstmtInsert_tDBOutput_1.setNull(9, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(9, uniques.code_rapporteur_source);
}

                        if(uniques.code_president_source == null) {
pstmtInsert_tDBOutput_1.setNull(10, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(10, uniques.code_president_source);
}

                        if(uniques.code_membre_source == null) {
pstmtInsert_tDBOutput_1.setNull(11, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(11, uniques.code_membre_source);
}

                        if(uniques.code_encadrant2_source == null) {
pstmtInsert_tDBOutput_1.setNull(12, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(12, uniques.code_encadrant2_source);
}

                        if(uniques.salle_source == null) {
pstmtInsert_tDBOutput_1.setNull(13, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(13, uniques.salle_source);
}

                        if(uniques.seance_source == null) {
pstmtInsert_tDBOutput_1.setNull(14, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(14, uniques.seance_source);
}

                        pstmtInsert_tDBOutput_1.setInt(15, uniques.score_completude);

                try {
                    int processedCount_tDBOutput_1 = pstmtInsert_tDBOutput_1.executeUpdate();
                    insertedCount_tDBOutput_1 += processedCount_tDBOutput_1;
                    rowsToCommitCount_tDBOutput_1 += processedCount_tDBOutput_1;
                    nb_line_tDBOutput_1++;
                } catch(java.lang.Exception e) {
globalMap.put("tDBOutput_1_ERROR_MESSAGE",e.getMessage());
                    whetherReject_tDBOutput_1 = true;
                        throw(e);
                }
            }
            if(!whetherReject_tDBOutput_1) {
            }
                commitCounter_tDBOutput_1++;

                if(commitEvery_tDBOutput_1 <= commitCounter_tDBOutput_1) {

                    if(rowsToCommitCount_tDBOutput_1 != 0){
                    }
                    conn_tDBOutput_1.commit();
                    if(rowsToCommitCount_tDBOutput_1 != 0){
                        rowsToCommitCount_tDBOutput_1 = 0;
                    }
                    commitCounter_tDBOutput_1=0;

                }


 


	tos_count_tDBOutput_1++;

/**
 * [tDBOutput_1 main ] stop
 */
	
	/**
	 * [tDBOutput_1 process_data_begin ] start
	 */

	

	
	
	currentComponent="tDBOutput_1";

	

 



/**
 * [tDBOutput_1 process_data_begin ] stop
 */
	
	/**
	 * [tDBOutput_1 process_data_end ] start
	 */

	

	
	
	currentComponent="tDBOutput_1";

	

 



/**
 * [tDBOutput_1 process_data_end ] stop
 */

} // End of branch "uniques"




// Start of branch "doublons"
if(doublons != null) { 



	
	/**
	 * [tLogRow_Doublons main ] start
	 */

	

	
	
	currentComponent="tLogRow_Doublons";

	
					if(execStat){
						runStat.updateStatOnConnection(iterateId,1,1
						
							,"doublons"
						
						);
					}
					
///////////////////////		
						



				strBuffer_tLogRow_Doublons = new StringBuilder();




   				
	    		if(doublons.annee_libelle != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.annee_libelle)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.fichier_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.fichier_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.code_sujet_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_sujet_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.sujet != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.sujet)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.type_stage_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.type_stage_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.societe_id_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.societe_id_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.code_date_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_date_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.code_encadrant_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_encadrant_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.code_rapporteur_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_rapporteur_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.code_president_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_president_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.code_membre_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_membre_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.code_encadrant2_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_encadrant2_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.salle_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.salle_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.seance_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.seance_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.score_completude)							
				);


							  			
 

                    if (globalMap.get("tLogRow_CONSOLE")!=null)
                    {
                    	consoleOut_tLogRow_Doublons = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
                    }
                    else
                    {
                    	consoleOut_tLogRow_Doublons = new java.io.PrintStream(new java.io.BufferedOutputStream(System.out));
                    	globalMap.put("tLogRow_CONSOLE",consoleOut_tLogRow_Doublons);
                    }
                    consoleOut_tLogRow_Doublons.println(strBuffer_tLogRow_Doublons.toString());
                    consoleOut_tLogRow_Doublons.flush();
                    nb_line_tLogRow_Doublons++;
//////

//////                    
                    
///////////////////////    			

 


	tos_count_tLogRow_Doublons++;

/**
 * [tLogRow_Doublons main ] stop
 */
	
	/**
	 * [tLogRow_Doublons process_data_begin ] start
	 */

	

	
	
	currentComponent="tLogRow_Doublons";

	

 



/**
 * [tLogRow_Doublons process_data_begin ] stop
 */
	
	/**
	 * [tLogRow_Doublons process_data_end ] start
	 */

	

	
	
	currentComponent="tLogRow_Doublons";

	

 



/**
 * [tLogRow_Doublons process_data_end ] stop
 */

} // End of branch "doublons"




	
	/**
	 * [tUniqRow_1 process_data_end ] start
	 */

	

	
	
	currentComponent="tUniqRow_1";

	

 



/**
 * [tUniqRow_1 process_data_end ] stop
 */

} // End of branch "stage_nettoye"




	
	/**
	 * [tMap_1 process_data_end ] start
	 */

	

	
	
	currentComponent="tMap_1";

	

 



/**
 * [tMap_1 process_data_end ] stop
 */



	
	/**
	 * [tDBInput_1 process_data_end ] start
	 */

	

	
	
	currentComponent="tDBInput_1";

	

 



/**
 * [tDBInput_1 process_data_end ] stop
 */
	
	/**
	 * [tDBInput_1 end ] start
	 */

	

	
	
	currentComponent="tDBInput_1";

	

	}
}finally{
	if (rs_tDBInput_1 != null) {
		rs_tDBInput_1.close();
	}
	if (stmt_tDBInput_1 != null) {
		stmt_tDBInput_1.close();
	}
		if(conn_tDBInput_1 != null && !conn_tDBInput_1.isClosed()) {
			
			conn_tDBInput_1.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
		}
}
globalMap.put("tDBInput_1_NB_LINE",nb_line_tDBInput_1);

 

ok_Hash.put("tDBInput_1", true);
end_Hash.put("tDBInput_1", System.currentTimeMillis());




/**
 * [tDBInput_1 end ] stop
 */

	
	/**
	 * [tMap_1 end ] start
	 */

	

	
	
	currentComponent="tMap_1";

	


// ###############################
// # Lookup hashes releasing
// ###############################      





				if(execStat){
			  		runStat.updateStat(resourceMap,iterateId,2,0,"row1");
			  	}
			  	
 

ok_Hash.put("tMap_1", true);
end_Hash.put("tMap_1", System.currentTimeMillis());




/**
 * [tMap_1 end ] stop
 */

	
	/**
	 * [tUniqRow_1 end ] start
	 */

	

	
	
	currentComponent="tUniqRow_1";

	

globalMap.put("tUniqRow_1_NB_UNIQUES",nb_uniques_tUniqRow_1);
globalMap.put("tUniqRow_1_NB_DUPLICATES",nb_duplicates_tUniqRow_1);

				if(execStat){
			  		runStat.updateStat(resourceMap,iterateId,2,0,"stage_nettoye");
			  	}
			  	
 

ok_Hash.put("tUniqRow_1", true);
end_Hash.put("tUniqRow_1", System.currentTimeMillis());




/**
 * [tUniqRow_1 end ] stop
 */

	
	/**
	 * [tDBOutput_1 end ] start
	 */

	

	
	
	currentComponent="tDBOutput_1";

	



        if(pstmtUpdate_tDBOutput_1 != null){
            pstmtUpdate_tDBOutput_1.close();
            resourceMap.remove("pstmtUpdate_tDBOutput_1");
        }
        if(pstmtInsert_tDBOutput_1 != null){
            pstmtInsert_tDBOutput_1.close();
            resourceMap.remove("pstmtInsert_tDBOutput_1");
        }
        if(pstmt_tDBOutput_1 != null) {
            pstmt_tDBOutput_1.close();
            resourceMap.remove("pstmt_tDBOutput_1");
        }
    resourceMap.put("statementClosed_tDBOutput_1", true);
    	if (commitCounter_tDBOutput_1 > 0 && rowsToCommitCount_tDBOutput_1 != 0) {
    		
    	}
    	conn_tDBOutput_1.commit();
    	if (commitCounter_tDBOutput_1 > 0 && rowsToCommitCount_tDBOutput_1 != 0) {
    		
			rowsToCommitCount_tDBOutput_1 = 0;
    	}
		commitCounter_tDBOutput_1 = 0;
    	
		
    	conn_tDBOutput_1 .close();
    	
    	resourceMap.put("finish_tDBOutput_1", true);
    	

	nb_line_deleted_tDBOutput_1=nb_line_deleted_tDBOutput_1+ deletedCount_tDBOutput_1;
	nb_line_update_tDBOutput_1=nb_line_update_tDBOutput_1 + updatedCount_tDBOutput_1;
	nb_line_inserted_tDBOutput_1=nb_line_inserted_tDBOutput_1 + insertedCount_tDBOutput_1;
	nb_line_rejected_tDBOutput_1=nb_line_rejected_tDBOutput_1 + rejectedCount_tDBOutput_1;
	
        globalMap.put("tDBOutput_1_NB_LINE",nb_line_tDBOutput_1);
        globalMap.put("tDBOutput_1_NB_LINE_UPDATED",nb_line_update_tDBOutput_1);
        globalMap.put("tDBOutput_1_NB_LINE_INSERTED",nb_line_inserted_tDBOutput_1);
        globalMap.put("tDBOutput_1_NB_LINE_DELETED",nb_line_deleted_tDBOutput_1);
        globalMap.put("tDBOutput_1_NB_LINE_REJECTED", nb_line_rejected_tDBOutput_1);
    

	

				if(execStat){
			  		runStat.updateStat(resourceMap,iterateId,2,0,"uniques");
			  	}
			  	
 

ok_Hash.put("tDBOutput_1", true);
end_Hash.put("tDBOutput_1", System.currentTimeMillis());




/**
 * [tDBOutput_1 end ] stop
 */




	
	/**
	 * [tLogRow_Doublons end ] start
	 */

	

	
	
	currentComponent="tLogRow_Doublons";

	


//////
//////
globalMap.put("tLogRow_Doublons_NB_LINE",nb_line_tLogRow_Doublons);

///////////////////////    			

				if(execStat){
			  		runStat.updateStat(resourceMap,iterateId,2,0,"doublons");
			  	}
			  	
 

ok_Hash.put("tLogRow_Doublons", true);
end_Hash.put("tLogRow_Doublons", System.currentTimeMillis());




/**
 * [tLogRow_Doublons end ] stop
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
	 * [tDBInput_1 finally ] start
	 */

	

	
	
	currentComponent="tDBInput_1";

	

 



/**
 * [tDBInput_1 finally ] stop
 */

	
	/**
	 * [tMap_1 finally ] start
	 */

	

	
	
	currentComponent="tMap_1";

	

 



/**
 * [tMap_1 finally ] stop
 */

	
	/**
	 * [tUniqRow_1 finally ] start
	 */

	

	
	
	currentComponent="tUniqRow_1";

	

 



/**
 * [tUniqRow_1 finally ] stop
 */

	
	/**
	 * [tDBOutput_1 finally ] start
	 */

	

	
	
	currentComponent="tDBOutput_1";

	



    try {
    if (resourceMap.get("statementClosed_tDBOutput_1") == null) {
                java.sql.PreparedStatement pstmtUpdateToClose_tDBOutput_1 = null;
                if ((pstmtUpdateToClose_tDBOutput_1 = (java.sql.PreparedStatement) resourceMap.remove("pstmtUpdate_tDBOutput_1")) != null) {
                    pstmtUpdateToClose_tDBOutput_1.close();
                }
                java.sql.PreparedStatement pstmtInsertToClose_tDBOutput_1 = null;
                if ((pstmtInsertToClose_tDBOutput_1 = (java.sql.PreparedStatement) resourceMap.remove("pstmtInsert_tDBOutput_1")) != null) {
                    pstmtInsertToClose_tDBOutput_1.close();
                }
                java.sql.PreparedStatement pstmtToClose_tDBOutput_1 = null;
                if ((pstmtToClose_tDBOutput_1 = (java.sql.PreparedStatement) resourceMap.remove("pstmt_tDBOutput_1")) != null) {
                    pstmtToClose_tDBOutput_1.close();
                }
    }
    } finally {
        if(resourceMap.get("finish_tDBOutput_1") == null){
            java.sql.Connection ctn_tDBOutput_1 = null;
            if((ctn_tDBOutput_1 = (java.sql.Connection)resourceMap.get("conn_tDBOutput_1")) != null){
                try {
                    ctn_tDBOutput_1.close();
                } catch (java.sql.SQLException sqlEx_tDBOutput_1) {
                    String errorMessage_tDBOutput_1 = "failed to close the connection in tDBOutput_1 :" + sqlEx_tDBOutput_1.getMessage();
                    System.err.println(errorMessage_tDBOutput_1);
                }
            }
        }
    }
 



/**
 * [tDBOutput_1 finally ] stop
 */




	
	/**
	 * [tLogRow_Doublons finally ] start
	 */

	

	
	
	currentComponent="tLogRow_Doublons";

	

 



/**
 * [tLogRow_Doublons finally ] stop
 */









				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tDBInput_1_SUBPROCESS_STATE", 1);
	}
	


public static class messageStruct implements routines.system.IPersistableRow<messageStruct> {
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_stages = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_stages = new byte[0];

	



    public void readData(ObjectInputStream dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		

		

        }

		
			finally {}
		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_stages) {

        	try {

        		int length = 0;
		

		

        }

		
			finally {}
		

      }


    }

    public void writeData(ObjectOutputStream dos) {
        try {

		
        }

			finally {}
		

    }
    
    public void writeData(org.jboss.marshalling.Marshaller dos) {
        try {

		
        }

			finally {}
		

    }


    public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("[");
	    sb.append("]");

	    return sb.toString();
    }

    /**
     * Compare keys
     */
    public int compareTo(messageStruct other) {

		int returnValue = -1;
		
	    return returnValue;
    }


    private int checkNullsAndCompare(Object object1, Object object2) {
        int returnValue = 0;
		if (object1 instanceof Comparable && object2 instanceof Comparable) {
            returnValue = ((Comparable) object1).compareTo(object2);
        } else if (object1 != null && object2 != null) {
            returnValue = compareStrings(object1.toString(), object2.toString());
        } else if (object1 == null && object2 != null) {
            returnValue = 1;
        } else if (object1 != null && object2 == null) {
            returnValue = -1;
        } else {
            returnValue = 0;
        }

        return returnValue;
    }

    private int compareStrings(String string1, String string2) {
        return string1.compareTo(string2);
    }


}
public void tMysqlInput_FusionProcess(final java.util.Map<String, Object> globalMap) throws TalendException {
	globalMap.put("tMysqlInput_Fusion_SUBPROCESS_STATE", 0);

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



		messageStruct message = new messageStruct();




	
	/**
	 * [tLogRow_Resultat begin ] start
	 */

	

	
		
		ok_Hash.put("tLogRow_Resultat", false);
		start_Hash.put("tLogRow_Resultat", System.currentTimeMillis());
		
	
	currentComponent="tLogRow_Resultat";

	
					if(execStat) {
						runStat.updateStatOnConnection(resourceMap,iterateId,0,0,"message");
					}
				
		int tos_count_tLogRow_Resultat = 0;
		

	///////////////////////
	
		final String OUTPUT_FIELD_SEPARATOR_tLogRow_Resultat = "|";
		java.io.PrintStream consoleOut_tLogRow_Resultat = null;
                    
                    
                StringBuilder sbHeader_tLogRow_Resultat = new StringBuilder();
                   
                    if (globalMap.get("tLogRow_CONSOLE")!=null)
                    {
                    	consoleOut_tLogRow_Resultat = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
                    }
                    else
                    {
                    	consoleOut_tLogRow_Resultat = new java.io.PrintStream(new java.io.BufferedOutputStream(System.out));
                    	globalMap.put("tLogRow_CONSOLE",consoleOut_tLogRow_Resultat);
                    }
                    consoleOut_tLogRow_Resultat.println(sbHeader_tLogRow_Resultat.toString());
                    consoleOut_tLogRow_Resultat.flush();
                    	

 		StringBuilder strBuffer_tLogRow_Resultat = null;
		int nb_line_tLogRow_Resultat = 0;
///////////////////////    			



 



/**
 * [tLogRow_Resultat begin ] stop
 */



	
	/**
	 * [tMysqlInput_Fusion begin ] start
	 */

	

	
		
		ok_Hash.put("tMysqlInput_Fusion", false);
		start_Hash.put("tMysqlInput_Fusion", System.currentTimeMillis());
		
	
	currentComponent="tMysqlInput_Fusion";

	
		int tos_count_tMysqlInput_Fusion = 0;
		
	
	
		    java.util.Calendar calendar_tMysqlInput_Fusion = java.util.Calendar.getInstance();
		    calendar_tMysqlInput_Fusion.set(0, 0, 0, 0, 0, 0);
		    java.util.Date year0_tMysqlInput_Fusion = calendar_tMysqlInput_Fusion.getTime();
		    int nb_line_tMysqlInput_Fusion = 0;
		    java.sql.Connection conn_tMysqlInput_Fusion = null;
				String driverClass_tMysqlInput_Fusion = "com.mysql.cj.jdbc.Driver";
			    java.lang.Class jdbcclazz_tMysqlInput_Fusion = java.lang.Class.forName(driverClass_tMysqlInput_Fusion);
				String dbUser_tMysqlInput_Fusion = "root";
				
				 
	final String decryptedPassword_tMysqlInput_Fusion = routines.system.PasswordEncryptUtil.decryptPassword("enc:routine.encryption.key.v1:0VddIXmB37k8/90eON231OEPL+oxk6rdoYHz5Qp/TqiqgdJNMZxMo2SutRY=");
				
				String dbPwd_tMysqlInput_Fusion = decryptedPassword_tMysqlInput_Fusion;
				
        String properties_tMysqlInput_Fusion = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        if (properties_tMysqlInput_Fusion == null || properties_tMysqlInput_Fusion.trim().length() == 0) {
            properties_tMysqlInput_Fusion = "";
        }
        String url_tMysqlInput_Fusion = "jdbc:mysql://" + "127.0.0.1" + ":" + "3306" + "/" + "gestion_stages" + "?" + properties_tMysqlInput_Fusion;
				
				conn_tMysqlInput_Fusion = java.sql.DriverManager.getConnection(url_tMysqlInput_Fusion,dbUser_tMysqlInput_Fusion,dbPwd_tMysqlInput_Fusion);
		        
		    
			java.sql.Statement stmt_tMysqlInput_Fusion = conn_tMysqlInput_Fusion.createStatement();

		    String dbquery_tMysqlInput_Fusion = "CALL sp_manuel_fusion_stages(\'"+ProjetStages.sql(ProjetStages.annee(context.fichier_access, context.annee_academique))+"\',\'"+ProjetStages.sql(ProjetStages.nomFichier(context.fichier_access, context.nom_source))+"\')";
		    

            	globalMap.put("tMysqlInput_Fusion_QUERY",dbquery_tMysqlInput_Fusion);
		    java.sql.ResultSet rs_tMysqlInput_Fusion = null;

		    try {
		    	rs_tMysqlInput_Fusion = stmt_tMysqlInput_Fusion.executeQuery(dbquery_tMysqlInput_Fusion);
		    	java.sql.ResultSetMetaData rsmd_tMysqlInput_Fusion = rs_tMysqlInput_Fusion.getMetaData();
		    	int colQtyInRs_tMysqlInput_Fusion = rsmd_tMysqlInput_Fusion.getColumnCount();

		    String tmpContent_tMysqlInput_Fusion = null;
		    
		    
		    while (rs_tMysqlInput_Fusion.next()) {
		        nb_line_tMysqlInput_Fusion++;
		        
					

 



/**
 * [tMysqlInput_Fusion begin ] stop
 */
	
	/**
	 * [tMysqlInput_Fusion main ] start
	 */

	

	
	
	currentComponent="tMysqlInput_Fusion";

	

 


	tos_count_tMysqlInput_Fusion++;

/**
 * [tMysqlInput_Fusion main ] stop
 */
	
	/**
	 * [tMysqlInput_Fusion process_data_begin ] start
	 */

	

	
	
	currentComponent="tMysqlInput_Fusion";

	

 



/**
 * [tMysqlInput_Fusion process_data_begin ] stop
 */

	
	/**
	 * [tLogRow_Resultat main ] start
	 */

	

	
	
	currentComponent="tLogRow_Resultat";

	
					if(execStat){
						runStat.updateStatOnConnection(iterateId,1,1
						
							,"message"
						
						);
					}
					
///////////////////////		
						



				strBuffer_tLogRow_Resultat = new StringBuilder();

 

                    if (globalMap.get("tLogRow_CONSOLE")!=null)
                    {
                    	consoleOut_tLogRow_Resultat = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
                    }
                    else
                    {
                    	consoleOut_tLogRow_Resultat = new java.io.PrintStream(new java.io.BufferedOutputStream(System.out));
                    	globalMap.put("tLogRow_CONSOLE",consoleOut_tLogRow_Resultat);
                    }
                    consoleOut_tLogRow_Resultat.println(strBuffer_tLogRow_Resultat.toString());
                    consoleOut_tLogRow_Resultat.flush();
                    nb_line_tLogRow_Resultat++;
//////

//////                    
                    
///////////////////////    			

 


	tos_count_tLogRow_Resultat++;

/**
 * [tLogRow_Resultat main ] stop
 */
	
	/**
	 * [tLogRow_Resultat process_data_begin ] start
	 */

	

	
	
	currentComponent="tLogRow_Resultat";

	

 



/**
 * [tLogRow_Resultat process_data_begin ] stop
 */
	
	/**
	 * [tLogRow_Resultat process_data_end ] start
	 */

	

	
	
	currentComponent="tLogRow_Resultat";

	

 



/**
 * [tLogRow_Resultat process_data_end ] stop
 */



	
	/**
	 * [tMysqlInput_Fusion process_data_end ] start
	 */

	

	
	
	currentComponent="tMysqlInput_Fusion";

	

 



/**
 * [tMysqlInput_Fusion process_data_end ] stop
 */
	
	/**
	 * [tMysqlInput_Fusion end ] start
	 */

	

	
	
	currentComponent="tMysqlInput_Fusion";

	

	}
}finally{
	if (rs_tMysqlInput_Fusion != null) {
		rs_tMysqlInput_Fusion.close();
	}
	if (stmt_tMysqlInput_Fusion != null) {
		stmt_tMysqlInput_Fusion.close();
	}
		if(conn_tMysqlInput_Fusion != null && !conn_tMysqlInput_Fusion.isClosed()) {
			
			conn_tMysqlInput_Fusion.close();
			
			if("com.mysql.cj.jdbc.Driver".equals((String)globalMap.get("driverClass_"))
			    && routines.system.BundleUtils.inOSGi()) {
			        Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread").
			            getMethod("checkedShutdown").invoke(null, (Object[]) null);
			}
			
		}
		
}

		   globalMap.put("tMysqlInput_Fusion_NB_LINE",nb_line_tMysqlInput_Fusion);
		


 

ok_Hash.put("tMysqlInput_Fusion", true);
end_Hash.put("tMysqlInput_Fusion", System.currentTimeMillis());




/**
 * [tMysqlInput_Fusion end ] stop
 */

	
	/**
	 * [tLogRow_Resultat end ] start
	 */

	

	
	
	currentComponent="tLogRow_Resultat";

	


//////
//////
globalMap.put("tLogRow_Resultat_NB_LINE",nb_line_tLogRow_Resultat);

///////////////////////    			

				if(execStat){
			  		runStat.updateStat(resourceMap,iterateId,2,0,"message");
			  	}
			  	
 

ok_Hash.put("tLogRow_Resultat", true);
end_Hash.put("tLogRow_Resultat", System.currentTimeMillis());




/**
 * [tLogRow_Resultat end ] stop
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
	 * [tMysqlInput_Fusion finally ] start
	 */

	

	
	
	currentComponent="tMysqlInput_Fusion";

	

 



/**
 * [tMysqlInput_Fusion finally ] stop
 */

	
	/**
	 * [tLogRow_Resultat finally ] start
	 */

	

	
	
	currentComponent="tLogRow_Resultat";

	

 



/**
 * [tLogRow_Resultat finally ] stop
 */



				}catch(java.lang.Exception e){	
					//ignore
				}catch(java.lang.Error error){
					//ignore
				}
				resourceMap = null;
			}
		

		globalMap.put("tMysqlInput_Fusion_SUBPROCESS_STATE", 1);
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
        final importer_stages importer_stagesClass = new importer_stages();

        int exitCode = importer_stagesClass.runJobInTOS(args);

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
            java.io.InputStream inContext = importer_stages.class.getClassLoader().getResourceAsStream("gestion_stages/importer_stages_0_1/contexts/" + contextStr + ".properties");
            if (inContext == null) {
                inContext = importer_stages.class.getClassLoader().getResourceAsStream("config/contexts/" + contextStr + ".properties");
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
                        context.setContextType("fichier_access", "id_String");
                        if(context.getStringValue("fichier_access") == null) {
                            context.fichier_access = null;
                        } else {
                            context.fichier_access=(String) context.getProperty("fichier_access");
                        }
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
                        context.setContextType("data_dir", "id_String");
                        if(context.getStringValue("data_dir") == null) {
                            context.data_dir = null;
                        } else {
                            context.data_dir=(String) context.getProperty("data_dir");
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
        if (parentContextMap != null && !parentContextMap.isEmpty()) {if (parentContextMap.containsKey("fichier_access")) {
                context.fichier_access = (String) parentContextMap.get("fichier_access");
            }if (parentContextMap.containsKey("annee_academique")) {
                context.annee_academique = (String) parentContextMap.get("annee_academique");
            }if (parentContextMap.containsKey("nom_source")) {
                context.nom_source = (String) parentContextMap.get("nom_source");
            }if (parentContextMap.containsKey("data_dir")) {
                context.data_dir = (String) parentContextMap.get("data_dir");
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
errorCode = null;tDBInput_1Process(globalMap);
if(!"failure".equals(status)) { status = "end"; }
}catch (TalendException e_tDBInput_1) {
globalMap.put("tDBInput_1_SUBPROCESS_STATE", -1);

e_tDBInput_1.printStackTrace();

}

this.globalResumeTicket = true;//to run tPostJob




        end = System.currentTimeMillis();

        if (watch) {
            System.out.println((end-startTime)+" milliseconds");
        }

        endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        if (false) {
            System.out.println((endUsedMemory - startUsedMemory) + " bytes memory increase when running : importer_stages");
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
 *     155935 characters generated by Talend Open Studio for Data Integration 
 *     on the 9 août 2026 à 11:52:44 CET
 ************************************************************************************************/