/* Refer the link below to learn more about the use cases of script.
https://help.sap.com/viewer/368c481cd6954bdfa5d0435479fd4eaf/Cloud/en-US/148851bf8192412cba1f9d2c17f4bd25.html

If you want to know more about the SCRIPT APIs, refer the link below
https://help.sap.com/doc/a56f52e1a58e4e2bac7f7adbf45b2e26/Cloud/en-US/index.html */
import com.sap.gateway.ip.core.customdev.util.Message;
import groovy.json.JsonSlurper
import groovy.json.JsonOutput

def Message processData(Message message) {
    
def bodyReader = message.getBody(java.io.Reader)
def jsonBody = new JsonSlurper().parse(bodyReader)

def overdue = jsonBody.overdue
//def overdue = jsonBody['overdue'] //or like this

message.setProperty('currency',overdue)

return message;
}

def Message calculateSegment(Message message) {

def bodyReader = message.getBody(java.io.Reader)
def jsonBody = new JsonSlurper().parse(bodyReader)

def netAmount = (jsonBody.netAmount ?: 0) as BigDecimal

    // calculateSegment
    String segment
    if (netAmount < 20) {
        segment = "LOW_VALUE"
    } else if (netAmount < 100) {
        segment = "STANDARD"
    } else {
        segment = "HIGH_VALUE"
    }

    // write back segment to payload (and optionally property/header)
    jsonBody.segment = segment
    message.setBody(JsonOutput.toJson(jsonBody))
    message.setProperty("segment", segment)


return message;
}
