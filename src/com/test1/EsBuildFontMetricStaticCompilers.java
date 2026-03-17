package com.test1;

public class EsBuildFontMetricStaticCompilers {
	private Integer buildIdentifier;
	private String staticCompilerCode;
	private boolean staticCompilerHeader;
	private Integer staticCompilerConfigId;
	private String staticCompileringSysName;
	private String metadataCount;
	private Integer bootstrapVersion;
	private Integer importBootstrapFont;
	private String importBootstrapCSS;
	private Integer onlyHeaderThreshold;
	private String excludeFooter;
	private String clickDelay;
	private String containment;

	public EsBuildFontMetricStaticCompilers() {

	}

	public EsBuildFontMetricStaticCompilers(Integer buildIdentifier, String staticCompilerCode,
			boolean staticCompilerHeader, Integer staticCompilerConfigId, String staticCompileringSysName,
			String metadataCount, Integer bootstrapVersion, Integer importBootstrapFont, String importBootstrapCSS,
			Integer onlyHeaderThreshold, String excludeFooter, String clickDelay, String containment) {
		super();
		this.buildIdentifier = buildIdentifier;
		this.staticCompilerCode = staticCompilerCode;
		this.staticCompilerHeader = staticCompilerHeader;
		this.staticCompilerConfigId = staticCompilerConfigId;
		this.staticCompileringSysName = staticCompileringSysName;
		this.metadataCount = metadataCount;
		this.bootstrapVersion = bootstrapVersion;
		this.importBootstrapFont = importBootstrapFont;
		this.importBootstrapCSS = importBootstrapCSS;
		this.onlyHeaderThreshold = onlyHeaderThreshold;
		this.excludeFooter = excludeFooter;
		this.clickDelay = clickDelay;
		this.containment = containment;
	}

	public Integer getBuildIdentifier() {
		return buildIdentifier;
	}

	public void setBuildIdentifier(Integer buildIdentifier) {
		this.buildIdentifier = buildIdentifier;
	}

	public String getStaticCompilerCode() {
		return staticCompilerCode;
	}

	public void setStaticCompilerCode(String staticCompilerCode) {
		this.staticCompilerCode = staticCompilerCode;
	}

	public boolean isStaticCompilerHeader() {
		return staticCompilerHeader;
	}

	public void setStaticCompilerHeader(boolean staticCompilerHeader) {
		this.staticCompilerHeader = staticCompilerHeader;
	}

	public Integer getStaticCompilerConfigId() {
		return staticCompilerConfigId;
	}

	public void setStaticCompilerConfigId(Integer staticCompilerConfigId) {
		this.staticCompilerConfigId = staticCompilerConfigId;
	}

	public String getStaticCompileringSysName() {
		return staticCompileringSysName;
	}

	public void setStaticCompileringSysName(String staticCompileringSysName) {
		this.staticCompileringSysName = staticCompileringSysName;
	}

	public String getMetadataCount() {
		return metadataCount;
	}

	public void setMetadataCount(String metadataCount) {
		this.metadataCount = metadataCount;
	}

	public Integer getBootstrapVersion() {
		return bootstrapVersion;
	}

	public void setBootstrapVersion(Integer bootstrapVersion) {
		this.bootstrapVersion = bootstrapVersion;
	}

	public Integer getImportBootstrapFont() {
		return importBootstrapFont;
	}

	public void setImportBootstrapFont(Integer importBootstrapFont) {
		this.importBootstrapFont = importBootstrapFont;
	}

	public String getImportBootstrapCSS() {
		return importBootstrapCSS;
	}

	public void setImportBootstrapCSS(String importBootstrapCSS) {
		this.importBootstrapCSS = importBootstrapCSS;
	}

	public Integer getOnlyHeaderThreshold() {
		return onlyHeaderThreshold;
	}

	public void setOnlyHeaderThreshold(Integer onlyHeaderThreshold) {
		this.onlyHeaderThreshold = onlyHeaderThreshold;
	}

	public String getExcludeFooter() {
		return excludeFooter;
	}

	public void setExcludeFooter(String excludeFooter) {
		this.excludeFooter = excludeFooter;
	}

	public String getClickDelay() {
		return clickDelay;
	}

	public void setClickDelay(String clickDelay) {
		this.clickDelay = clickDelay;
	}

	public String getContainment() {
		return containment;
	}

	public void setContainment(String containment) {
		this.containment = containment;
	}

}
