package com.qtc.pages;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public abstract class BasePage{


    private static final String DEEP_HELPERS=
            "function deepAll(r,s,out){"
            +"r.querySelectorAll(s).forEach(e=>out.push(e));"
            +"r.querySelectorAll('*').forEach(e=>{if(e.shadowRoot)"
            +"{deepAll(e.shadowRoot,s,out);}});"
            +"return out;}"
            +"function deepVisible(s){"
            +"return deepAll(document,s,[]).filter(e=>e.offsetWidth>0 && e.offsetHeight>0);}";

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    // functionalites in a base page type,click,check visibility,gettext
    protected BasePage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
        this.wait.ignoring(StaleElementReferenceException.class);
    }

    protected WebElement visible(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    protected void type(By locator,String text){
        WebElement box=visible(locator);
        box.clear();
        box.sendKeys(text);
    }
    protected void click(By locator){
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected String textOf(By locator){
        return visible(locator).getText();
    }

    private boolean runInPage(String body,Object... args){
        Object result=((JavascriptExecutor) driver).executeScript(DEEP_HELPERS+body,args);
        return Boolean.TRUE.equals(result);
    }

    protected void deepWaitVisible(String css){
        wait.until(d->runInPage("return deepVisible(arguments[0]).length>0;",css));
    }

    protected void deepClick(String css){
        wait.until(d->runInPage("const m=deepVisible(arguments[0]); if(m.length===0){return false;}"+"m[0].click(); return true;",css));
    }

    protected void deepType(String css,String text){
        wait.until(d->runInPage(
                "const m=deepVisible(arguments[0]);if(m.length==0){return false;}"
                +"m[0].focus(); return true;",css
        ));

        new Actions(driver).sendKeys(text).sendKeys(Keys.TAB).perform();
        wait.until(d->runInPage(
                "const m=deepVisible(arguments[0]);"
                +"return m.length>0 && m[0].value==arguments[1];",css,text
        ));
    }

    protected String deepText(String css){
        return wait.until(d->{
            Object value=((JavascriptExecutor) d).executeScript(DEEP_HELPERS+"const m=deepVisible(arguments[0]);return m.length===0?null:m[0].textContent;",css);
            return value==null?null:value.toString();
        });
    }

    public String errorBannerTitle(){
        return deepText("records-record-edit-error-header h2");
    }

    public String errorBannerFields(){
        return deepText("records-record-edit-error ul.errorsList");
    }

    public String deepValueNow(String css){
        Object value=((JavascriptExecutor) driver).executeScript(DEEP_HELPERS+"const m=deepVisible(arguments[0]);return m.length===0 ? null:m[0].value;",css);
        return value ==null ?null : value.toString();
    }

    protected void deepTypeKeepFocus(String css,String text){
        wait.until(d->runInPage("const m=deepVisible(arguments[0]); if(m.length===0){return false;}m[0].focus();return true;",css));
        new Actions(driver).sendKeys(text).perform();
        wait.until(d->runInPage("const m=deepVisible(arguments[0]);return m.length>0 && m[0].value===arguments[1];",css,text));
    }

    protected String deepHtmlAroundTextNow(String text, int levels) {
        Object value = ((JavascriptExecutor) driver).executeScript(
                DEEP_HELPERS
                        + "function up(e){return e.parentElement || (e.getRootNode() && e.getRootNode().host) || null;}"
                        + "const t=arguments[0]; const n=arguments[1];"
                        + "const hits=deepAll(document,'*',[]).filter(e=>e.offsetWidth>0 && e.children.length===0 && (e.textContent||'').indexOf(t)>=0);"
                        + "if(hits.length===0){return '';}"
                        + "let e=hits[0]; for(let i=0;i<n;i++){const p=up(e); if(!p){break;} e=p;}"
                        + "return e.outerHTML.slice(0,4000);", text, levels);
        return value == null ? "" : value.toString();
    }

    protected boolean deepHasVisibleWithText(String css,String text){
        Object result=((JavascriptExecutor) driver).executeScript(DEEP_HELPERS+"return deepVisible(arguments[0]).some(e=>(e.textContent||'').indexOf(arguments[1])>=0);",css,text);
        return Boolean.TRUE.equals(result);
    }

}