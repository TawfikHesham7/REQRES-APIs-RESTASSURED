package getReqst_Single_User;

public class getReqst_Single_User_KEYS_Values {

// A- API get single user keys
    private static final String _META = "_meta." ;

    //
    private static final String  CTA = "cta" ;
    private static final  String POWERED_BY = "powered_by" ;
    private static final String DOCS_URL = "docs_url" ;

    private static final String  UPGARDE_URL = "upgrade_url" ;
    private static final String     EXAMPLE_URL = "example_url" ;
    private  static final String VARIENT = "variant" ;
    private static final String MESSAGE = "message" ;
    private static final String LABEL = "label" ;
    private static final String URL = "url" ;
    private static final String CONTEXT = "context" ;
// -----------------------------------
    // API get single user Values
    private static final String  Expected_POWERED_BY = "ReqRes" ;
    private static final String Expected_DOCS_URL= "https://reqres.in/docs" ;
    private static final String  Expected_UPGARDE_URL = "https://app.reqres.in/upgrade" ;
    private static final String Expected_EXAMPLE_URL = "https://reqres.in/docs#example-app" ;
    private static final String EXPECTED_VARIANT= "key_v1" ;
    private static final String EXPECTED_MESSAGE = "You are on the shared demo";
    private static  final String EXPECTED_LABEL= "Get a free key" ;
    private static final String EXPECTED_URL = "https://app.reqres.in/?utm_source=reqres_api&utm_medium=json&utm_campaign=demo_meta_key" ;
    private static  final String EXPECTED_CONTEXT = "keyless_success" ;
    // A1 : API get single user keys Methods
    public static String getMeta(){return _META ;}
    public static String getCTA(){return CTA ;}

    public static String  getpowered_by() {return getMeta()+""+POWERED_BY ;}
    public static String getdocs_url(){return getMeta()+""+DOCS_URL ;}
    public static String getUPGARDE_URL(){return getMeta()+""+UPGARDE_URL ;}
    public static String getEXAMPLE_URL(){return getMeta()+""+ EXAMPLE_URL ; }
    public static String getVarient(){return getMeta()+""+ VARIENT ; }
    public static String getMessage(){return getMeta()+""+ MESSAGE ; }

    public static String getLabel() {return getMeta() + "" + getCTA() + "." + LABEL;}
    public static String getURL(){return getMeta() + "" + getCTA() + "." + URL; }
    public static String getContext(){return getMeta() + "" + CONTEXT; }
//--------------------------------------------------------
    //B1- API get single user Methods values
      public static String getExpected_POWERED_BY(){return Expected_POWERED_BY ;}
      public static   String getExpected_UPGARDE_URL(){return Expected_UPGARDE_URL;}
      public static String getExpected_EXAMPLE_URL(){return Expected_EXAMPLE_URL ; }
    public static String getExpected_VARIANT(){return EXPECTED_VARIANT ;}
    public static String getEXPECTED_MESSAGE(){return EXPECTED_MESSAGE ; }
    public static String getExpected_Label(){return  EXPECTED_LABEL ;}
    public static String getExpectedURL(){return EXPECTED_URL ; }
    public static String getExpectedContext(){return EXPECTED_CONTEXT ;}




















}
