
package br.com.contmatic.prova;

import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Testes do Projeto Empresa")
@SelectPackages("br.com.contmatic.prova")
@IncludeClassNamePatterns(".*Test")
public class TestRunner {
}
