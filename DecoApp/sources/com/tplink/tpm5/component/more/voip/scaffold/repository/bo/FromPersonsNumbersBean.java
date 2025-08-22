package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import java.io.Serializable;
import java.util.List;

public class FromPersonsNumbersBean implements Serializable {
    private List<String> numbers;
    private List<String> persons;

    public FromPersonsNumbersBean() {
    }

    public FromPersonsNumbersBean(List<String> list, List<String> list2) {
        this.persons = list;
        this.numbers = list2;
    }

    public boolean equals(Object obj) {
        List<String> list;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FromPersonsNumbersBean fromPersonsNumbersBean = (FromPersonsNumbersBean) obj;
        List<String> list2 = this.numbers;
        if ((list2 == null || list2.equals(fromPersonsNumbersBean.getNumbers())) && ((list = this.persons) == null || list.equals(fromPersonsNumbersBean.getPersons()))) {
            return (this.numbers != null || fromPersonsNumbersBean.getNumbers() == null) && !(this.persons == null && fromPersonsNumbersBean.getPersons() == null);
        }
        return false;
    }

    public List<String> getNumbers() {
        return this.numbers;
    }

    public List<String> getPersons() {
        return this.persons;
    }

    public int hashCode() {
        return 0;
    }

    public void setNumbers(List<String> list) {
        this.numbers = list;
    }

    public void setPersons(List<String> list) {
        this.persons = list;
    }
}
