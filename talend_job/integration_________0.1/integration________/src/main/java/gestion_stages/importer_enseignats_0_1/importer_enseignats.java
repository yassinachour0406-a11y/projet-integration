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


package gestion_stages.importer_enseignats_0_1;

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
 * Job: importer_enseignats Purpose: Extrait, nettoie, dédoublonne et charge les enseignants.<br>
 * Description: Extrait, nettoie, dédoublonne et charge les enseignants. <br>
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status 
 */
public class importer_enseignats implements TalendJob {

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
	private final String jobName = "importer_enseignats";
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
				importer_enseignats.this.exception = e;
			}
		}
		if (!(e instanceof TalendException)) {
		try {
			for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
				if (m.getName().compareTo(currentComponent + "_error") == 0) {
					m.invoke(importer_enseignats.this, new Object[] { e , currentComponent, globalMap});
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
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_enseignats = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_enseignats = new byte[0];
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
				
			    public String code_enseignant_source;

				public String getCode_enseignant_source () {
					return this.code_enseignant_source;
				}
				
			    public String cle_enseignant;

				public String getCle_enseignant () {
					return this.cle_enseignant;
				}
				
			    public String nom;

				public String getNom () {
					return this.nom;
				}
				
			    public String prenom;

				public String getPrenom () {
					return this.prenom;
				}
				
			    public String email;

				public String getEmail () {
					return this.email;
				}
				


	@Override
	public int hashCode() {
		if (this.hashCodeDirty) {
			final int prime = PRIME;
			int result = DEFAULT_HASHCODE;
	
						result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
					
						result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
					
						result = prime * result + ((this.code_enseignant_source == null) ? 0 : this.code_enseignant_source.hashCode());
					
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
					
						if (this.code_enseignant_source == null) {
							if (other.code_enseignant_source != null)
								return false;
						
						} else if (!this.code_enseignant_source.equals(other.code_enseignant_source))
						
							return false;
					

		return true;
    }

	public void copyDataTo(uniquesStruct other) {

		other.annee_libelle = this.annee_libelle;
	            other.fichier_source = this.fichier_source;
	            other.code_enseignant_source = this.code_enseignant_source;
	            other.cle_enseignant = this.cle_enseignant;
	            other.nom = this.nom;
	            other.prenom = this.prenom;
	            other.email = this.email;
	            
	}

	public void copyKeysDataTo(uniquesStruct other) {

		other.annee_libelle = this.annee_libelle;
	            	other.fichier_source = this.fichier_source;
	            	other.code_enseignant_source = this.code_enseignant_source;
	            	
	}




	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_enseignant_source = readString(dis);
					
					this.cle_enseignant = readString(dis);
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_enseignant_source = readString(dis);
					
					this.cle_enseignant = readString(dis);
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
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
				
						writeString(this.code_enseignant_source,dos);
					
					// String
				
						writeString(this.cle_enseignant,dos);
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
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
				
						writeString(this.code_enseignant_source,dos);
					
					// String
				
						writeString(this.cle_enseignant,dos);
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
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
		sb.append(",code_enseignant_source="+code_enseignant_source);
		sb.append(",cle_enseignant="+cle_enseignant);
		sb.append(",nom="+nom);
		sb.append(",prenom="+prenom);
		sb.append(",email="+email);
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

					
						returnValue = checkNullsAndCompare(this.code_enseignant_source, other.code_enseignant_source);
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
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_enseignats = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_enseignats = new byte[0];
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
				
			    public String code_enseignant_source;

				public String getCode_enseignant_source () {
					return this.code_enseignant_source;
				}
				
			    public String cle_enseignant;

				public String getCle_enseignant () {
					return this.cle_enseignant;
				}
				
			    public String nom;

				public String getNom () {
					return this.nom;
				}
				
			    public String prenom;

				public String getPrenom () {
					return this.prenom;
				}
				
			    public String email;

				public String getEmail () {
					return this.email;
				}
				


	@Override
	public int hashCode() {
		if (this.hashCodeDirty) {
			final int prime = PRIME;
			int result = DEFAULT_HASHCODE;
	
						result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
					
						result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
					
						result = prime * result + ((this.code_enseignant_source == null) ? 0 : this.code_enseignant_source.hashCode());
					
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
					
						if (this.code_enseignant_source == null) {
							if (other.code_enseignant_source != null)
								return false;
						
						} else if (!this.code_enseignant_source.equals(other.code_enseignant_source))
						
							return false;
					

		return true;
    }

	public void copyDataTo(doublonsStruct other) {

		other.annee_libelle = this.annee_libelle;
	            other.fichier_source = this.fichier_source;
	            other.code_enseignant_source = this.code_enseignant_source;
	            other.cle_enseignant = this.cle_enseignant;
	            other.nom = this.nom;
	            other.prenom = this.prenom;
	            other.email = this.email;
	            
	}

	public void copyKeysDataTo(doublonsStruct other) {

		other.annee_libelle = this.annee_libelle;
	            	other.fichier_source = this.fichier_source;
	            	other.code_enseignant_source = this.code_enseignant_source;
	            	
	}




	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_enseignant_source = readString(dis);
					
					this.cle_enseignant = readString(dis);
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_enseignant_source = readString(dis);
					
					this.cle_enseignant = readString(dis);
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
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
				
						writeString(this.code_enseignant_source,dos);
					
					// String
				
						writeString(this.cle_enseignant,dos);
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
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
				
						writeString(this.code_enseignant_source,dos);
					
					// String
				
						writeString(this.cle_enseignant,dos);
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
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
		sb.append(",code_enseignant_source="+code_enseignant_source);
		sb.append(",cle_enseignant="+cle_enseignant);
		sb.append(",nom="+nom);
		sb.append(",prenom="+prenom);
		sb.append(",email="+email);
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

					
						returnValue = checkNullsAndCompare(this.code_enseignant_source, other.code_enseignant_source);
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

public static class enseignant_nettoyeStruct implements routines.system.IPersistableRow<enseignant_nettoyeStruct> {
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_enseignats = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_enseignats = new byte[0];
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
				
			    public String code_enseignant_source;

				public String getCode_enseignant_source () {
					return this.code_enseignant_source;
				}
				
			    public String cle_enseignant;

				public String getCle_enseignant () {
					return this.cle_enseignant;
				}
				
			    public String nom;

				public String getNom () {
					return this.nom;
				}
				
			    public String prenom;

				public String getPrenom () {
					return this.prenom;
				}
				
			    public String email;

				public String getEmail () {
					return this.email;
				}
				


	@Override
	public int hashCode() {
		if (this.hashCodeDirty) {
			final int prime = PRIME;
			int result = DEFAULT_HASHCODE;
	
						result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
					
						result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
					
						result = prime * result + ((this.code_enseignant_source == null) ? 0 : this.code_enseignant_source.hashCode());
					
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
		final enseignant_nettoyeStruct other = (enseignant_nettoyeStruct) obj;
		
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
					
						if (this.code_enseignant_source == null) {
							if (other.code_enseignant_source != null)
								return false;
						
						} else if (!this.code_enseignant_source.equals(other.code_enseignant_source))
						
							return false;
					

		return true;
    }

	public void copyDataTo(enseignant_nettoyeStruct other) {

		other.annee_libelle = this.annee_libelle;
	            other.fichier_source = this.fichier_source;
	            other.code_enseignant_source = this.code_enseignant_source;
	            other.cle_enseignant = this.cle_enseignant;
	            other.nom = this.nom;
	            other.prenom = this.prenom;
	            other.email = this.email;
	            
	}

	public void copyKeysDataTo(enseignant_nettoyeStruct other) {

		other.annee_libelle = this.annee_libelle;
	            	other.fichier_source = this.fichier_source;
	            	other.code_enseignant_source = this.code_enseignant_source;
	            	
	}




	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_enseignant_source = readString(dis);
					
					this.cle_enseignant = readString(dis);
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.annee_libelle = readString(dis);
					
					this.fichier_source = readString(dis);
					
					this.code_enseignant_source = readString(dis);
					
					this.cle_enseignant = readString(dis);
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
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
				
						writeString(this.code_enseignant_source,dos);
					
					// String
				
						writeString(this.cle_enseignant,dos);
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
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
				
						writeString(this.code_enseignant_source,dos);
					
					// String
				
						writeString(this.cle_enseignant,dos);
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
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
		sb.append(",code_enseignant_source="+code_enseignant_source);
		sb.append(",cle_enseignant="+cle_enseignant);
		sb.append(",nom="+nom);
		sb.append(",prenom="+prenom);
		sb.append(",email="+email);
	    sb.append("]");

	    return sb.toString();
    }

    /**
     * Compare keys
     */
    public int compareTo(enseignant_nettoyeStruct other) {

		int returnValue = -1;
		
						returnValue = checkNullsAndCompare(this.annee_libelle, other.annee_libelle);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.fichier_source, other.fichier_source);
						if(returnValue != 0) {
							return returnValue;
						}

					
						returnValue = checkNullsAndCompare(this.code_enseignant_source, other.code_enseignant_source);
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
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_enseignats = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_enseignats = new byte[0];

	
			    public Long code_enseignant_source;

				public Long getCode_enseignant_source () {
					return this.code_enseignant_source;
				}
				
			    public String nom;

				public String getNom () {
					return this.nom;
				}
				
			    public String prenom;

				public String getPrenom () {
					return this.prenom;
				}
				
			    public String email;

				public String getEmail () {
					return this.email;
				}
				
			    public String cin;

				public String getCin () {
					return this.cin;
				}
				
			    public String identifiant_stable;

				public String getIdentifiant_stable () {
					return this.identifiant_stable;
				}
				



	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_enseignant_source = null;
           				} else {
           			    	this.code_enseignant_source = dis.readLong();
           				}
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
					this.cin = readString(dis);
					
					this.identifiant_stable = readString(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
			            length = dis.readByte();
           				if (length == -1) {
           	    			this.code_enseignant_source = null;
           				} else {
           			    	this.code_enseignant_source = dis.readLong();
           				}
					
					this.nom = readString(dis);
					
					this.prenom = readString(dis);
					
					this.email = readString(dis);
					
					this.cin = readString(dis);
					
					this.identifiant_stable = readString(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }

    public void writeData(ObjectOutputStream dos) {
        try {

		
					// Long
				
						if(this.code_enseignant_source == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_enseignant_source);
		            	}
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
					// String
				
						writeString(this.cin,dos);
					
					// String
				
						writeString(this.identifiant_stable,dos);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }
    
    public void writeData(org.jboss.marshalling.Marshaller dos) {
        try {

		
					// Long
				
						if(this.code_enseignant_source == null) {
			                dos.writeByte(-1);
						} else {
               				dos.writeByte(0);
           			    	dos.writeLong(this.code_enseignant_source);
		            	}
					
					// String
				
						writeString(this.nom,dos);
					
					// String
				
						writeString(this.prenom,dos);
					
					// String
				
						writeString(this.email,dos);
					
					// String
				
						writeString(this.cin,dos);
					
					// String
				
						writeString(this.identifiant_stable,dos);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }


    public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("[");
		sb.append("code_enseignant_source="+String.valueOf(code_enseignant_source));
		sb.append(",nom="+nom);
		sb.append(",prenom="+prenom);
		sb.append(",email="+email);
		sb.append(",cin="+cin);
		sb.append(",identifiant_stable="+identifiant_stable);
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
enseignant_nettoyeStruct enseignant_nettoye = new enseignant_nettoyeStruct();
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
        } else if (updateKeyCount_tDBOutput_1 == 7 && true) {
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

String tableName_tDBOutput_1 = "stg_manuel_enseignant";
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
		

		 
	final String decryptedPassword_tDBOutput_1 = routines.system.PasswordEncryptUtil.decryptPassword("enc:routine.encryption.key.v1:Mrl7RRQ87A84aEa0mrznPqpfkxnsTEeGTgJXeRz7/GClXhKhhyvk20yLlbw=");

		String dbPwd_tDBOutput_1 = decryptedPassword_tDBOutput_1;
		java.lang.Class.forName(driverClass_tDBOutput_1);
		
		conn_tDBOutput_1 = java.sql.DriverManager.getConnection(url_tDBOutput_1, dbUser_tDBOutput_1, dbPwd_tDBOutput_1);
		
	
	resourceMap.put("conn_tDBOutput_1", conn_tDBOutput_1);
        conn_tDBOutput_1.setAutoCommit(false);
        int commitEvery_tDBOutput_1 = 1000;
        int commitCounter_tDBOutput_1 = 0;

int count_tDBOutput_1=0;
    	
	    java.sql.PreparedStatement pstmt_tDBOutput_1 = conn_tDBOutput_1.prepareStatement("SELECT COUNT(1) FROM `" + "stg_manuel_enseignant" + "` WHERE `annee_libelle` = ? AND `fichier_source` = ? AND `code_enseignant_source` = ?");
	    resourceMap.put("pstmt_tDBOutput_1", pstmt_tDBOutput_1);
	    String insert_tDBOutput_1 = "INSERT INTO `" + "stg_manuel_enseignant" + "` (`annee_libelle`,`fichier_source`,`code_enseignant_source`,`cle_enseignant`,`nom`,`prenom`,`email`) VALUES (?,?,?,?,?,?,?)";
	        
	    java.sql.PreparedStatement pstmtInsert_tDBOutput_1 = conn_tDBOutput_1.prepareStatement(insert_tDBOutput_1);
	    resourceMap.put("pstmtInsert_tDBOutput_1", pstmtInsert_tDBOutput_1);
	    String update_tDBOutput_1 = "UPDATE `" + "stg_manuel_enseignant" + "` SET `cle_enseignant` = ?,`nom` = ?,`prenom` = ?,`email` = ? WHERE `annee_libelle` = ? AND `fichier_source` = ? AND `code_enseignant_source` = ?";
	    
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
				
				sbHeader_tLogRow_Doublons.append("code_enseignant_source");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("cle_enseignant");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("nom");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("prenom");
				
    			sbHeader_tLogRow_Doublons.append("\t");
				
				sbHeader_tLogRow_Doublons.append("email");
				
                   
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
						runStat.updateStatOnConnection(resourceMap,iterateId,0,0,"enseignant_nettoye");
					}
				
		int tos_count_tUniqRow_1 = 0;
		

	
		class KeyStruct_tUniqRow_1 {
	
			private static final int DEFAULT_HASHCODE = 1;
		    private static final int PRIME = 31;
		    private int hashCode = DEFAULT_HASHCODE;
		    public boolean hashCodeDirty = true;
	
	        
					String annee_libelle;
					String fichier_source;
					String code_enseignant_source;        
	        
		    @Override
			public int hashCode() {
				if (this.hashCodeDirty) {
					final int prime = PRIME;
					int result = DEFAULT_HASHCODE;
			
								result = prime * result + ((this.annee_libelle == null) ? 0 : this.annee_libelle.hashCode());
								
								result = prime * result + ((this.fichier_source == null) ? 0 : this.fichier_source.hashCode());
								
								result = prime * result + ((this.code_enseignant_source == null) ? 0 : this.code_enseignant_source.hashCode());
								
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
								
									if (this.code_enseignant_source == null) {
										if (other.code_enseignant_source != null) 
											return false;
								
									} else if (!this.code_enseignant_source.equals(other.code_enseignant_source))
								 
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
enseignant_nettoyeStruct enseignant_nettoye_tmp = new enseignant_nettoyeStruct();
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
	        
    		
    		
    		 
	final String decryptedPassword_tDBInput_1 = routines.system.PasswordEncryptUtil.decryptPassword("enc:routine.encryption.key.v1:PsxL5Rvogx438DbUmN29fO/7YjOYsx0spDR8Rw==");
		   	
	        String dbPwd_tDBInput_1 = decryptedPassword_tDBInput_1;
	        
			conn_tDBInput_1 = java.sql.DriverManager.getConnection(url_tDBInput_1,dbUser_tDBInput_1,dbPwd_tDBInput_1);
		    
			java.sql.Statement stmt_tDBInput_1 = conn_tDBInput_1.createStatement();

		    String dbquery_tDBInput_1 = "SELECT [Code Enseignant] AS code_enseignant_source, [Nom Enseignant] AS nom, [Prénom Enseignant] AS prenom, [Mail] AS e"
+"mail, [CIN] AS cin, [Identifiant] AS identifiant_stable FROM [T21Enseignant] WHERE [Code Enseignant] IS NOT NULL";
		    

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
								row1.code_enseignant_source = null;
							} else {
		                          
            row1.code_enseignant_source = rs_tDBInput_1.getLong(1);
            if(rs_tDBInput_1.wasNull()){
                    row1.code_enseignant_source = null;
            }
		                    }
							if(colQtyInRs_tDBInput_1 < 2) {
								row1.nom = null;
							} else {
	                         		
        	row1.nom = routines.system.JDBCUtil.getString(rs_tDBInput_1, 2, false);
		                    }
							if(colQtyInRs_tDBInput_1 < 3) {
								row1.prenom = null;
							} else {
	                         		
        	row1.prenom = routines.system.JDBCUtil.getString(rs_tDBInput_1, 3, false);
		                    }
							if(colQtyInRs_tDBInput_1 < 4) {
								row1.email = null;
							} else {
	                         		
        	row1.email = routines.system.JDBCUtil.getString(rs_tDBInput_1, 4, false);
		                    }
							if(colQtyInRs_tDBInput_1 < 5) {
								row1.cin = null;
							} else {
	                         		
        	row1.cin = routines.system.JDBCUtil.getString(rs_tDBInput_1, 5, false);
		                    }
							if(colQtyInRs_tDBInput_1 < 6) {
								row1.identifiant_stable = null;
							} else {
	                         		
        	row1.identifiant_stable = routines.system.JDBCUtil.getString(rs_tDBInput_1, 6, false);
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

enseignant_nettoye = null;


// # Output table : 'enseignant_nettoye'
enseignant_nettoye_tmp.annee_libelle = ProjetStages.annee(context.fichier_access, context.annee_academique);
enseignant_nettoye_tmp.fichier_source = ProjetStages.nomFichier(context.fichier_access, context.nom_source);
enseignant_nettoye_tmp.code_enseignant_source = row1.code_enseignant_source == null ? null : String.valueOf(row1.code_enseignant_source);
enseignant_nettoye_tmp.cle_enseignant = ProjetStages.cleEnseignant(row1.cin,row1.identifiant_stable,row1.email,row1.nom,row1.prenom,ProjetStages.annee(context.fichier_access, context.annee_academique),row1.code_enseignant_source);
enseignant_nettoye_tmp.nom = row1.nom == null ? null : row1.nom.trim().toUpperCase();
enseignant_nettoye_tmp.prenom = row1.prenom == null ? null : row1.prenom.trim();
enseignant_nettoye_tmp.email = row1.email == null ? null : row1.email.trim().toLowerCase();
enseignant_nettoye = enseignant_nettoye_tmp;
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
// Start of branch "enseignant_nettoye"
if(enseignant_nettoye != null) { 



	
	/**
	 * [tUniqRow_1 main ] start
	 */

	

	
	
	currentComponent="tUniqRow_1";

	
					if(execStat){
						runStat.updateStatOnConnection(iterateId,1,1
						
							,"enseignant_nettoye"
						
						);
					}
					
doublons = null;			uniques = null;			
if(enseignant_nettoye.annee_libelle == null){
	finder_tUniqRow_1.annee_libelle = null;
}else{
	finder_tUniqRow_1.annee_libelle = enseignant_nettoye.annee_libelle.toLowerCase();
}
if(enseignant_nettoye.fichier_source == null){
	finder_tUniqRow_1.fichier_source = null;
}else{
	finder_tUniqRow_1.fichier_source = enseignant_nettoye.fichier_source.toLowerCase();
}
if(enseignant_nettoye.code_enseignant_source == null){
	finder_tUniqRow_1.code_enseignant_source = null;
}else{
	finder_tUniqRow_1.code_enseignant_source = enseignant_nettoye.code_enseignant_source.toLowerCase();
}	
finder_tUniqRow_1.hashCodeDirty = true;
if (!keystUniqRow_1.contains(finder_tUniqRow_1)) {
		KeyStruct_tUniqRow_1 new_tUniqRow_1 = new KeyStruct_tUniqRow_1();

		
if(enseignant_nettoye.annee_libelle == null){
	new_tUniqRow_1.annee_libelle = null;
}else{
	new_tUniqRow_1.annee_libelle = enseignant_nettoye.annee_libelle.toLowerCase();
}
if(enseignant_nettoye.fichier_source == null){
	new_tUniqRow_1.fichier_source = null;
}else{
	new_tUniqRow_1.fichier_source = enseignant_nettoye.fichier_source.toLowerCase();
}
if(enseignant_nettoye.code_enseignant_source == null){
	new_tUniqRow_1.code_enseignant_source = null;
}else{
	new_tUniqRow_1.code_enseignant_source = enseignant_nettoye.code_enseignant_source.toLowerCase();
}
		
		keystUniqRow_1.add(new_tUniqRow_1);if(uniques == null){ 
	
	uniques = new uniquesStruct();
}uniques.annee_libelle = enseignant_nettoye.annee_libelle;			uniques.fichier_source = enseignant_nettoye.fichier_source;			uniques.code_enseignant_source = enseignant_nettoye.code_enseignant_source;			uniques.cle_enseignant = enseignant_nettoye.cle_enseignant;			uniques.nom = enseignant_nettoye.nom;			uniques.prenom = enseignant_nettoye.prenom;			uniques.email = enseignant_nettoye.email;					
		nb_uniques_tUniqRow_1++;
	} else {
if(doublons == null){ 
	
	doublons = new doublonsStruct();
}				doublons.annee_libelle = enseignant_nettoye.annee_libelle;			doublons.fichier_source = enseignant_nettoye.fichier_source;			doublons.code_enseignant_source = enseignant_nettoye.code_enseignant_source;			doublons.cle_enseignant = enseignant_nettoye.cle_enseignant;			doublons.nom = enseignant_nettoye.nom;			doublons.prenom = enseignant_nettoye.prenom;			doublons.email = enseignant_nettoye.email;			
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

                    if(uniques.code_enseignant_source == null) {
pstmt_tDBOutput_1.setNull(3, java.sql.Types.VARCHAR);
} else {pstmt_tDBOutput_1.setString(3, uniques.code_enseignant_source);
}

            int checkCount_tDBOutput_1 = -1;
            try (java.sql.ResultSet rs_tDBOutput_1 = pstmt_tDBOutput_1.executeQuery()) {
                while(rs_tDBOutput_1.next()) {
                    checkCount_tDBOutput_1 = rs_tDBOutput_1.getInt(1);
                }
            }
            if(checkCount_tDBOutput_1 > 0) {
                        if(uniques.cle_enseignant == null) {
pstmtUpdate_tDBOutput_1.setNull(1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(1, uniques.cle_enseignant);
}

                        if(uniques.nom == null) {
pstmtUpdate_tDBOutput_1.setNull(2, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(2, uniques.nom);
}

                        if(uniques.prenom == null) {
pstmtUpdate_tDBOutput_1.setNull(3, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(3, uniques.prenom);
}

                        if(uniques.email == null) {
pstmtUpdate_tDBOutput_1.setNull(4, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(4, uniques.email);
}

                        if(uniques.annee_libelle == null) {
pstmtUpdate_tDBOutput_1.setNull(5 + count_tDBOutput_1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(5 + count_tDBOutput_1, uniques.annee_libelle);
}

                        if(uniques.fichier_source == null) {
pstmtUpdate_tDBOutput_1.setNull(6 + count_tDBOutput_1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(6 + count_tDBOutput_1, uniques.fichier_source);
}

                        if(uniques.code_enseignant_source == null) {
pstmtUpdate_tDBOutput_1.setNull(7 + count_tDBOutput_1, java.sql.Types.VARCHAR);
} else {pstmtUpdate_tDBOutput_1.setString(7 + count_tDBOutput_1, uniques.code_enseignant_source);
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

                        if(uniques.code_enseignant_source == null) {
pstmtInsert_tDBOutput_1.setNull(3, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(3, uniques.code_enseignant_source);
}

                        if(uniques.cle_enseignant == null) {
pstmtInsert_tDBOutput_1.setNull(4, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(4, uniques.cle_enseignant);
}

                        if(uniques.nom == null) {
pstmtInsert_tDBOutput_1.setNull(5, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(5, uniques.nom);
}

                        if(uniques.prenom == null) {
pstmtInsert_tDBOutput_1.setNull(6, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(6, uniques.prenom);
}

                        if(uniques.email == null) {
pstmtInsert_tDBOutput_1.setNull(7, java.sql.Types.VARCHAR);
} else {pstmtInsert_tDBOutput_1.setString(7, uniques.email);
}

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
    			


   				
	    		if(doublons.code_enseignant_source != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.code_enseignant_source)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.cle_enseignant != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.cle_enseignant)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.nom != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.nom)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.prenom != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.prenom)							
				);


							
	    		} //  			

    			strBuffer_tLogRow_Doublons.append("|");
    			


   				
	    		if(doublons.email != null) { //              
                    							
       
				strBuffer_tLogRow_Doublons.append(
				                String.valueOf(doublons.email)							
				);


							
	    		} //  			
 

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

} // End of branch "enseignant_nettoye"




	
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
			  		runStat.updateStat(resourceMap,iterateId,2,0,"enseignant_nettoye");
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
    final static byte[] commonByteArrayLock_GESTION_STAGES_importer_enseignats = new byte[0];
    static byte[] commonByteArray_GESTION_STAGES_importer_enseignats = new byte[0];

	
			    public String message;

				public String getMessage () {
					return this.message;
				}
				



	private String readString(ObjectInputStream dis) throws IOException{
		String strReturn = null;
		int length = 0;
        length = dis.readInt();
		if (length == -1) {
			strReturn = null;
		} else {
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			dis.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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
			if(length > commonByteArray_GESTION_STAGES_importer_enseignats.length) {
				if(length < 1024 && commonByteArray_GESTION_STAGES_importer_enseignats.length == 0) {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[1024];
				} else {
   					commonByteArray_GESTION_STAGES_importer_enseignats = new byte[2 * length];
   				}
			}
			unmarshaller.readFully(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length);
			strReturn = new String(commonByteArray_GESTION_STAGES_importer_enseignats, 0, length, utf8Charset);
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

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.message = readString(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }
    
    public void readData(org.jboss.marshalling.Unmarshaller dis) {

		synchronized(commonByteArrayLock_GESTION_STAGES_importer_enseignats) {

        	try {

        		int length = 0;
		
					this.message = readString(dis);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);

		

        }

		

      }


    }

    public void writeData(ObjectOutputStream dos) {
        try {

		
					// String
				
						writeString(this.message,dos);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }
    
    public void writeData(org.jboss.marshalling.Marshaller dos) {
        try {

		
					// String
				
						writeString(this.message,dos);
					
        	} catch (IOException e) {
	            throw new RuntimeException(e);
        }


    }


    public String toString() {

		StringBuilder sb = new StringBuilder();
		sb.append(super.toString());
		sb.append("[");
		sb.append("message="+message);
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
				
				sbHeader_tLogRow_Resultat.append("message");
				
                   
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
				
				 
	final String decryptedPassword_tMysqlInput_Fusion = routines.system.PasswordEncryptUtil.decryptPassword("enc:routine.encryption.key.v1:JVB+qcltBvMBzUDv8ZguYT7C6Iapi0yoXk5mD19/2FRKDwJSp6mk6WcULRI=");
				
				String dbPwd_tMysqlInput_Fusion = decryptedPassword_tMysqlInput_Fusion;
				
        String properties_tMysqlInput_Fusion = "useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        if (properties_tMysqlInput_Fusion == null || properties_tMysqlInput_Fusion.trim().length() == 0) {
            properties_tMysqlInput_Fusion = "";
        }
        String url_tMysqlInput_Fusion = "jdbc:mysql://" + "127.0.0.1" + ":" + "3306" + "/" + "gestion_stages" + "?" + properties_tMysqlInput_Fusion;
				
				conn_tMysqlInput_Fusion = java.sql.DriverManager.getConnection(url_tMysqlInput_Fusion,dbUser_tMysqlInput_Fusion,dbPwd_tMysqlInput_Fusion);
		        
		    
			java.sql.Statement stmt_tMysqlInput_Fusion = conn_tMysqlInput_Fusion.createStatement();

		    String dbquery_tMysqlInput_Fusion = "CALL sp_manuel_fusion_enseignants(\'"+ProjetStages.sql(ProjetStages.annee(context.fichier_access, context.annee_academique))+"\',\'"+ProjetStages.sql(ProjetStages.nomFichier(context.fichier_access, context.nom_source))+"\')";
		    

            	globalMap.put("tMysqlInput_Fusion_QUERY",dbquery_tMysqlInput_Fusion);
		    java.sql.ResultSet rs_tMysqlInput_Fusion = null;

		    try {
		    	rs_tMysqlInput_Fusion = stmt_tMysqlInput_Fusion.executeQuery(dbquery_tMysqlInput_Fusion);
		    	java.sql.ResultSetMetaData rsmd_tMysqlInput_Fusion = rs_tMysqlInput_Fusion.getMetaData();
		    	int colQtyInRs_tMysqlInput_Fusion = rsmd_tMysqlInput_Fusion.getColumnCount();

		    String tmpContent_tMysqlInput_Fusion = null;
		    
		    
		    while (rs_tMysqlInput_Fusion.next()) {
		        nb_line_tMysqlInput_Fusion++;
		        
							if(colQtyInRs_tMysqlInput_Fusion < 1) {
								message.message = null;
							} else {
	                         		
        	message.message = routines.system.JDBCUtil.getString(rs_tMysqlInput_Fusion, 1, false);
		                    }
					

 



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




   				
	    		if(message.message != null) { //              
                    							
       
				strBuffer_tLogRow_Resultat.append(
				                String.valueOf(message.message)							
				);


							
	    		} //  			
 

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
        final importer_enseignats importer_enseignatsClass = new importer_enseignats();

        int exitCode = importer_enseignatsClass.runJobInTOS(args);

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
            java.io.InputStream inContext = importer_enseignats.class.getClassLoader().getResourceAsStream("gestion_stages/importer_enseignats_0_1/contexts/" + contextStr + ".properties");
            if (inContext == null) {
                inContext = importer_enseignats.class.getClassLoader().getResourceAsStream("config/contexts/" + contextStr + ".properties");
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
            System.out.println((endUsedMemory - startUsedMemory) + " bytes memory increase when running : importer_enseignats");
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
 *     121929 characters generated by Talend Open Studio for Data Integration 
 *     on the 9 août 2026 à 11:52:42 CET
 ************************************************************************************************/