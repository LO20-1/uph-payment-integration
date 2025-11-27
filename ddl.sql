USE master
-- ePayment.dbo.Inquiry_Detail_OCS definition

-- Drop table

-- DROP TABLE ePayment.dbo.Inquiry_Detail_OCS;

CREATE TABLE Inquiry_Detail_OCS (
	Inquiry_ID numeric(17,0) NOT NULL,
	Student_id varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	KD_PIUT varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Piutang_Awal_Per_Item money NULL,
	Payment_Per_Item money NULL,
	Piutang_AMT money NULL,
	DUE_DATE datetime NOT NULL,
	CONSTRAINT PK_Inquiry_Detail_OCS PRIMARY KEY (Student_id,Inquiry_ID,KD_PIUT,DUE_DATE)
);

SELECT * FROM Inquiry_Detail_OCS 



-- ePayment.dbo.Payment_Batch_Trx definition

-- Drop table

-- DROP TABLE ePayment.dbo.Payment_Batch_Trx;

CREATE TABLE Payment_Batch_Trx (
	Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	EMPLID varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	TRX_AMOUNT money NOT NULL,
	SOFI_CODE varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Payment_date datetime NOT NULL,
	Original_Respon_Code varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Last_Action varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Last_Payment_Batch_Process_Log_Id numeric(17,2) NULL,
	Last_Respon_Code varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Number_Retry_Posting int NULL,
	CONSTRAINT PK_Payment_Batch_Trx__Trx_Seq_Number PRIMARY KEY (Trx_Seq_Number)
);
 CREATE NONCLUSTERED INDEX _dta_index_Payment_Batch_Trx_32_39671189__K10_K9_1_2_3_4_5 ON dbo.Payment_Batch_Trx (  Number_Retry_Posting ASC  , Last_Respon_Code ASC  )  
	 INCLUDE ( EMPLID , Payment_date , SOFI_CODE , TRX_AMOUNT , Trx_Seq_Number ) 
	 WITH (  PAD_INDEX = OFF ,FILLFACTOR = 100  ,SORT_IN_TEMPDB = OFF , IGNORE_DUP_KEY = OFF , STATISTICS_NORECOMPUTE = OFF , ONLINE = OFF , ALLOW_ROW_LOCKS = ON , ALLOW_PAGE_LOCKS = ON  )
	 ON [PRIMARY ] ;
	
	
SELECT * FROM Payment_Batch_Trx 



-- ePayment.dbo.Payment_Trx definition

-- Drop table

-- DROP TABLE ePayment.dbo.Payment_Trx;

CREATE TABLE Payment_Trx (
	Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Respon_Code varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Channel_Code varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Area_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Payment_Date datetime NOT NULL,
	Thn_Akd varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Sem_Akd bigint NULL,
	Student_Id varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Trx_Amount money NULL,
	Student_Type_Id tinyint NULL,
	NO_SLIP varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	No_Peserta varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	ID_MST_PMB2 int NULL,
	DISC money NULL,
	DENDA money NULL,
	Due_Date datetime NULL,
	Fee_Trx_Provider money NULL,
	Fee_Trx_CA money NULL,
	Fee_Base_Total money NULL,
	Fee_Trx_ToStudent money NULL,
	ID_MST_PMB2_Next int NULL,
	NewNIM varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Trx_Type_ID varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	emplid varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Inquiry_ID numeric(17,0) NULL,
	CONSTRAINT PK_Payment_Trx PRIMARY KEY (Trx_Seq_Number)
);
 CREATE NONCLUSTERED INDEX NCI__Payment_Trx__Student_Id__Respon_code__Payment_Date__Inquiry_ID ON dbo.Payment_Trx (  Student_Id ASC  , Respon_Code ASC  , Payment_Date ASC  , Inquiry_ID ASC  )  
	 WITH (  PAD_INDEX = OFF ,FILLFACTOR = 100  ,SORT_IN_TEMPDB = OFF , IGNORE_DUP_KEY = OFF , STATISTICS_NORECOMPUTE = OFF , ONLINE = OFF , ALLOW_ROW_LOCKS = ON , ALLOW_PAGE_LOCKS = ON  )
	 ON [PRIMARY ] ;
 CREATE NONCLUSTERED INDEX NCI__Payment_Trx__emplid__Respon_code__Payment_Date__Inquiry_ID ON dbo.Payment_Trx (  emplid ASC  , Respon_Code ASC  , Payment_Date DESC  , Inquiry_ID DESC  )  
	 WITH (  PAD_INDEX = OFF ,FILLFACTOR = 100  ,SORT_IN_TEMPDB = OFF , IGNORE_DUP_KEY = OFF , STATISTICS_NORECOMPUTE = OFF , ONLINE = OFF , ALLOW_ROW_LOCKS = ON , ALLOW_PAGE_LOCKS = ON  )
	 ON [PRIMARY ] ;
 CREATE NONCLUSTERED INDEX _dta_index_Payment_Trx_32_1387151987__K6D_K2_K1_K3_K4_K9_10 ON dbo.Payment_Trx (  Payment_Date DESC  , Respon_Code ASC  , Trx_Seq_Number ASC  , CA_ID ASC  , Channel_Code ASC  , Student_Id ASC  )  
	 INCLUDE ( Trx_Amount ) 
	 WITH (  PAD_INDEX = OFF ,FILLFACTOR = 100  ,SORT_IN_TEMPDB = OFF , IGNORE_DUP_KEY = OFF , STATISTICS_NORECOMPUTE = OFF , ONLINE = OFF , ALLOW_ROW_LOCKS = ON , ALLOW_PAGE_LOCKS = ON  )
	 ON [PRIMARY ] ;

SELECT * FROM Payment_Trx
	



-- ePayment.dbo.CA_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.CA_Master;

CREATE TABLE CA_Master (
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Short_Name varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Full_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Provider_ID varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Sending_Time_Recap datetime NULL,
	Folder_Recap varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Recap_File_Name varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Rekening_Bank varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Urut_Cicil varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	Sofi_code varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CONSTRAINT PK_CA_Master PRIMARY KEY (CA_ID,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM CA_Master S



-- ePayment.dbo.Channel_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.Channel_Master;

CREATE TABLE Channel_Master (
	Channel_Code varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Channel_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT Channel_Master_PK PRIMARY KEY (Channel_Code,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM Channel_Master  



-- ePayment.dbo.Trx_Type_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.Trx_Type_Master;

CREATE TABLE Trx_Type_Master (
	Trx_Type_ID varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Trx_Type_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Fix_Amount bit NULL,
	Trx_Amount money NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT PK_Trx_Type_Master PRIMARY KEY (Trx_Type_ID,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM Trx_Type_Master 


-- ePayment.dbo.Beasiswa_Block definition

-- Drop table

-- DROP TABLE ePayment.dbo.Beasiswa_Block;

CREATE TABLE Beasiswa_Block (
	student_id varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Block_Start_Date datetime NULL,
	Block_End_Date datetime NULL,
	CONSTRAINT PK_Beasiswa_Block PRIMARY KEY (student_id)
);


SELECT * FROM Beasiswa_Block 



-- ePayment.dbo.Matrix_CA_Area_Prog definition

-- Drop table

-- DROP TABLE ePayment.dbo.Matrix_CA_Area_Prog;

CREATE TABLE Matrix_CA_Area_Prog (
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Area_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Acad_Prog varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Sofi_Code varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT PK_Matrix_CA_Area_Prog_IDX PRIMARY KEY (CA_ID,Area_Code,Acad_Prog,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM Matrix_CA_Area_Prog 



-- ePayment.dbo.UPH_Area_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.UPH_Area_Master;

CREATE TABLE UPH_Area_Master (
	Area_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Area_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Institution varchar(5) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT UPH_Area_Master_PK PRIMARY KEY (Area_Code,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM UPH_Area_Master 



-- ePayment.dbo.OPCS_KUOTA definition

-- Drop table

-- DROP TABLE ePayment.dbo.OPCS_KUOTA;

CREATE TABLE OPCS_KUOTA (
	AREA_CODE varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	ACAD_PROG varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	STRM varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	KUOTA_AWAL int NULL,
	KUOTA_AS_OFF datetime NULL,
	KUOTA_CUR int NULL,
	CONSTRAINT PK_OPCS_KUOTA PRIMARY KEY (AREA_CODE,ACAD_PROG,STRM)
);


SELECT * FROM OPCS_KUOTA 



-- ePayment.dbo.Inquiry_Trx definition

-- Drop table

-- DROP TABLE ePayment.dbo.Inquiry_Trx;

CREATE TABLE Inquiry_Trx (
	Student_Id varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Respon_Code varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Channel_Code varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Area_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Trx_Amount money NULL,
	Inquiry_Date datetime NOT NULL,
	THN_AKD varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	SEM_AKD bigint NULL,
	Trx_Type_ID varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	EmplID varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CONSTRAINT PK_Inquiry_Trx PRIMARY KEY (Student_Id,Inquiry_Date)
);
 CREATE NONCLUSTERED INDEX _dta_index_Inquiry_Trx_32_958626458__K7D_K1_2_3_4_6 ON dbo.Inquiry_Trx (  Inquiry_Date DESC  , Student_Id ASC  )  
	 INCLUDE ( CA_ID , Channel_Code , Respon_Code , Trx_Amount ) 
	 WITH (  PAD_INDEX = OFF ,FILLFACTOR = 100  ,SORT_IN_TEMPDB = OFF , IGNORE_DUP_KEY = OFF , STATISTICS_NORECOMPUTE = OFF , ONLINE = OFF , ALLOW_ROW_LOCKS = ON , ALLOW_PAGE_LOCKS = ON  )
	 ON [PRIMARY ] ;


SELECT * FROM Inquiry_Trx 



-- ePayment.dbo.Inquiry_Log definition

-- Drop table

-- DROP TABLE ePayment.dbo.Inquiry_Log;

CREATE TABLE Inquiry_Log (
	Inquiry_log_id numeric(32,0) IDENTITY(1,1) NOT NULL,
	Student_Id varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Inquiry_Id numeric(32,0) NULL,
	Event_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Time_Event datetime NOT NULL,
	CONSTRAINT PK_Inquiry_Log PRIMARY KEY (Student_Id,Inquiry_log_id)
);


SELECT * FROM Inquiry_Log 



-- ePayment.dbo.Reversal_Trx definition

-- Drop table

-- DROP TABLE ePayment.dbo.Reversal_Trx;

CREATE TABLE Reversal_Trx (
	Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Reversal_By_Process_Rekap bit NULL,
	Respon_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Reversal_Date datetime NULL,
	CONSTRAINT Reversal_Trx_PK PRIMARY KEY (Trx_Seq_Number)
);


SELECT * FROM Reversal_Trx 



-- ePayment.dbo.Payment_Log definition

-- Drop table

-- DROP TABLE ePayment.dbo.Payment_Log;

CREATE TABLE Payment_Log (
	Payment_log_id numeric(32,0) IDENTITY(1,1) NOT NULL,
	Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Event_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Time_Event datetime NOT NULL,
	CONSTRAINT PK_Payment_Log PRIMARY KEY (Trx_Seq_Number,Payment_log_id)
);


SELECT * FROM Payment_Log 



-- ePayment.dbo.Inquiry_Header_OCS definition

-- Drop table

-- DROP TABLE ePayment.dbo.Inquiry_Header_OCS;

CREATE TABLE Inquiry_Header_OCS (
	Student_Id varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	EmplID varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	campus_id varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	nama varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	JENJANG varchar(5) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Thn_Masuk varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Piutang_Sem varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Piutang_Thn varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Respon_Code varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Trx_Amount money NULL,
	Inquiry_Date datetime NOT NULL,
	THN_AKD varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	SEM_AKD bigint NULL,
	Inquiry_ID numeric(17,0) IDENTITY(1,1) NOT NULL,
	FLAG_UPDATE_KUOTA tinyint NULL,
	ACAD_PROG varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	STRM varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	scc_row_add_dttm datetime NULL,
	CONSTRAINT PK_Inquiry_Header_OCS PRIMARY KEY (Student_Id,Inquiry_ID)
);
 CREATE NONCLUSTERED INDEX NCI__Inquiry_Header_OCS ON dbo.Inquiry_Header_OCS (  Student_Id ASC  , Inquiry_Date DESC  )  
	 WITH (  PAD_INDEX = OFF ,FILLFACTOR = 90   ,SORT_IN_TEMPDB = OFF , IGNORE_DUP_KEY = OFF , STATISTICS_NORECOMPUTE = OFF , ONLINE = OFF , ALLOW_ROW_LOCKS = ON , ALLOW_PAGE_LOCKS = ON  )
	 ON [PRIMARY ] ;
 CREATE NONCLUSTERED INDEX NCI__Inquiry_Header_OCS__Inquiry_ID__scc_row_add_dttm ON dbo.Inquiry_Header_OCS (  Inquiry_ID DESC  , scc_row_add_dttm ASC  )  
	 WITH (  PAD_INDEX = OFF ,FILLFACTOR = 90   ,SORT_IN_TEMPDB = OFF , IGNORE_DUP_KEY = OFF , STATISTICS_NORECOMPUTE = OFF , ONLINE = OFF , ALLOW_ROW_LOCKS = ON , ALLOW_PAGE_LOCKS = ON  )
	 ON [PRIMARY ] ;
	
	
SELECT * FROM Inquiry_Header_OCS E



-- ePayment.dbo.Payment_Fail_Trx definition

-- Drop table

-- DROP TABLE ePayment.dbo.Payment_Fail_Trx;

CREATE TABLE Payment_Fail_Trx (
	Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Respon_Code varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Channel_Code varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Area_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Payment_Date datetime NOT NULL,
	Thn_Akd varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Sem_Akd bigint NULL,
	Student_Id varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Trx_Amount money NULL,
	Student_Type_Id tinyint NULL,
	NO_SLIP varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	No_Peserta varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	ID_MST_PMB2 int NULL,
	DISC money NULL,
	DENDA money NULL,
	Due_Date datetime NULL,
	Fee_Trx_Provider money NULL,
	Fee_Trx_CA money NULL,
	Fee_Base_Total money NULL,
	Fee_Trx_ToStudent money NULL,
	ID_MST_PMB2_Next int NULL,
	NewNIM varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Trx_Type_ID varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	emplid varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Inquiry_ID numeric(17,0) NULL
);


SELECT * FROM Payment_Fail_Trx 




-- newuph2.dbo.MST_UPH definition

-- Drop table

-- DROP TABLE newuph2.dbo.MST_UPH;

CREATE TABLE MST_UPH (
	ID_MST_UPH int IDENTITY(1,1) NOT NULL,
	AKTIF bit DEFAULT 0 NOT NULL,
	THN_AKD char(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	SEM_AKD tinyint NULL,
	THN_SKS varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	THN_REG varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	THN_BPP varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	NM_UNIV varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'UNIVERSITAS PELITA HARAPAN' NULL,
	AL_UNIV varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'KARAWACI' NULL,
	NM_REKTOR varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'Jonathan L. Parapak, M.Eng.Sc.' NULL,
	NM_DIR varchar(100) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'Drs. Demson R.H. Goeltom,M.Pd' NULL,
	NM_PR1 varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'Prof. Dr. John E. Batubara' NULL,
	NM_PR2 varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	NM_PR3 varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	NM_PR4 varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	NM_PR5 varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	TGL_AW_NILAI_UTS datetime NULL,
	TGL_AK_NILAI_UTS datetime NULL,
	TGL_AW_NILAI_UAS datetime NULL,
	TGL_AK_NILAI_UAS datetime NULL,
	TGL_BTS_BT_MHS datetime NULL,
	TGL_BTS_BT_ADAK datetime NULL,
	KD_PTI_KOP varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 31034 NULL,
	KD_YYS varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 1031034 NULL,
	EMAIL varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'infomhs@uph.edu' NULL,
	WEBSITE varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS DEFAULT 'www.uph.edu' NULL,
	TGL_BTS_SYR_MK datetime NULL,
	TGL_BTS_JAD_UJI datetime NULL,
	TGL_BTS_JAD_FK datetime NULL,
	JudulReport varchar(255) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Tanggal_Batas_Bayar_Semester datetime NULL,
	Tanggal_Batas_Bobot datetime NULL,
	Maks_OpenClass int NULL
);


SELECT * FROM MST_UPH 




-- ePayment.dbo.Respon_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.Respon_Master;

CREATE TABLE Respon_Master (
	Respon_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Respon_Description varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Used_By_Inquiry bit NULL,
	Used_By_Payment bit NULL,
	Used_By_Reversal bit NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT Respon_Master_PK PRIMARY KEY (Respon_Code)
);


SELECT * FROM Respon_Master





-- ePayment.dbo.Student_Type_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.Student_Type_Master;

CREATE TABLE Student_Type_Master (
	Student_Type_Id tinyint NOT NULL,
	Student_Type_Name varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Check_Life_Year_Entry bit NULL,
	Life_Year_Entry tinyint NULL,
	Min_Trx_Amount money NULL,
	Max_Trx_Amount money NULL,
	ByPass_Min_Amount_Trx bit NULL,
	Fee_Min_Amt_Trx_ToStudent numeric(3,2) NULL,
	Fee_Normal_Amt_Trx_ToStudent numeric(3,2) NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT Student_Type_Master_PK PRIMARY KEY (Student_Type_Id,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM Student_Type_Master




-- ePayment.dbo.Student_CA_Screen_Struk_Layout definition

-- Drop table

-- DROP TABLE ePayment.dbo.Student_CA_Screen_Struk_Layout;

CREATE TABLE Student_CA_Screen_Struk_Layout (
	Student_type_id varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Area_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Screen_Layout_ID tinyint NULL,
	Struk_Layout_ID tinyint NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT Student_CA_Screen_Struk_Layout_PK PRIMARY KEY (CA_ID,Area_Code,Student_type_id,Begin_Effective_Date,End_Effective_Date)
);



SELECT * FROM Student_CA_Screen_Struk_Layout



-- ePayment.dbo.CA_Fee definition

-- Drop table

-- DROP TABLE ePayment.dbo.CA_Fee;

CREATE TABLE CA_Fee (
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Provider_Trx_Fee money NULL,
	Provider_Payment_Method tinyint NULL,
	CA_Trx_Fee money NULL,
	CA_Payment_Method tinyint NULL,
	Fee_Base_Total money NULL,
	Min_Trx_Number numeric(10,0) NULL,
	Min_Trx_Ammount money NULL,
	Max_Trx_Number numeric(10,0) NULL,
	Max_Trx_Ammount money NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT CA_Fee_PK PRIMARY KEY (CA_ID,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM CA_Fee



-- ePayment.dbo.Screen_Layout_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.Screen_Layout_Master;

CREATE TABLE Screen_Layout_Master (
	Screen_Layout_ID tinyint NOT NULL,
	Row_No tinyint NOT NULL,
	Desc_Row varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	KD_PIUT varchar(6) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT PK_Screen_Layout_Master PRIMARY KEY (Screen_Layout_ID,Row_No,KD_PIUT,Begin_Effective_Date,End_Effective_Date)
);

SELECT * FROM Screen_Layout_Master



-- ePayment.dbo.Inquiry_Header_OCS2 definition

-- Drop table

-- DROP TABLE ePayment.dbo.Inquiry_Header_OCS2;

CREATE TABLE Inquiry_Header_OCS2 (
	inquiry_id numeric(17,0) NOT NULL,
	INSTITUTION varchar(5) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	ACAD_CAREER varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	ACAD_PROG varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	STDNT_CAR_NBR int NULL,
	EFFDT datetime NULL,
	EFFSEQ int NULL,
	PROG_STATUS varchar(5) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	PROG_ACTION varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	ACTION_DT datetime NULL,
	[METHOD] varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	CONSTRAINT PK__Inquiry_Header_O__0EF836A4 PRIMARY KEY (inquiry_id)
);

SELECT * FROM Inquiry_Header_OCS2


-- ePayment.dbo.System_Parameter_ePayment definition

-- Drop table

-- DROP TABLE ePayment.dbo.System_Parameter_ePayment;

CREATE TABLE System_Parameter_ePayment (
	Parameter_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Parameter_Value varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Parameter_Description varchar(MAX) COLLATE SQL_Latin1_General_CP1_CI_AS NULL
);

SELECT * FROM System_Parameter_ePayment



-- ePayment.dbo.Form_UnUsed definition

-- Drop table

-- DROP TABLE ePayment.dbo.Form_UnUsed;

CREATE TABLE Form_UnUsed (
	noform_unused bigint NULL
);


SELECT * FROM Form_UnUsed



-- ePayment.dbo.Payment_Detail_Trx definition

-- Drop table

-- DROP TABLE ePayment.dbo.Payment_Detail_Trx;

CREATE TABLE Payment_Detail_Trx (
	Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Piutang_ID bigint NOT NULL,
	CONSTRAINT PK_Payment_Detail_Trx_1 PRIMARY KEY (Trx_Seq_Number,Piutang_ID)
);


SELECT * FROM Payment_Detail_Trx



-- ePayment.dbo.Struk_Layout_Master definition

-- Drop table

-- DROP TABLE ePayment.dbo.Struk_Layout_Master;

CREATE TABLE Struk_Layout_Master (
	Struk_Layout_ID tinyint NOT NULL,
	Row_No tinyint NOT NULL,
	Desc_Row varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	KD_PIUT varchar(6) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT PK_Struk_Layout_Master PRIMARY KEY (Struk_Layout_ID,Row_No,KD_PIUT,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM Struk_Layout_Master



CREATE TABLE Matrix_Allow_Batch (
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Channel_Code varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Allow_Payment_Batch tinyint NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT PK_Allow_Batch_Matrix__CA_ID__Channel_Code PRIMARY KEY (CA_ID,Channel_Code,Begin_Effective_Date,End_Effective_Date)
);


SELECT * FROM Matrix_Allow_Batch



-- ePayment.dbo.Matrix_CA_Area_Prog definition

-- Drop table

-- DROP TABLE ePayment.dbo.Matrix_CA_Area_Prog;

CREATE TABLE Matrix_CA_Area_Prog (
	CA_ID varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Area_Code varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Acad_Prog varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Sofi_Code varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Begin_Effective_Date datetime NOT NULL,
	End_Effective_Date datetime NOT NULL,
	Input_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Input_Date datetime NULL,
	Update_By varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Update_Date datetime NULL,
	CONSTRAINT PK_Matrix_CA_Area_Prog_IDX PRIMARY KEY (CA_ID,Area_Code,Acad_Prog,Begin_Effective_Date,End_Effective_Date)
);



-- ePayment.dbo.Last_Payment definition

-- Drop table

-- DROP TABLE ePayment.dbo.Last_Payment;

CREATE TABLE Last_Payment (
	Last_Payment_Date datetime NULL,
	Last_Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NULL
);


SELECT * FROM Last_Payment


-- ePayment.dbo.Payment_Batch_Process_Log definition

-- Drop table

-- DROP TABLE ePayment.dbo.Payment_Batch_Process_Log;

CREATE TABLE Payment_Batch_Process_Log (
	Payment_Batch_Process_Log_Id numeric(17,0) IDENTITY(1,1) NOT NULL,
	Trx_Seq_Number varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Event_Type varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Event_Name varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Event_Time datetime NOT NULL,
	Respon_Code varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS NULL,
	Start_Web_Service datetime NULL,
	End_Web_Service datetime NULL,
	Input_By varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS NOT NULL,
	Input_Date datetime NOT NULL,
	CONSTRAINT PK_Payment_Payment_Batch_Process_Log PRIMARY KEY (Trx_Seq_Number,Payment_Batch_Process_Log_Id)
);


SELECT * FROM Payment_Batch_Process_Log



-- ePayment.dbo.Blok_Kd_Piutang definition

-- Drop table

-- DROP TABLE ePayment.dbo.Blok_Kd_Piutang;

CREATE TABLE ePayment.dbo.Blok_Kd_Piutang (
	kd_piut varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS NULL
);
















