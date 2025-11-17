rootProject.name = "second-brain"

include("common")

include("services:eureka-server")
include("services:api-gateway")
include("services:auth-service")
include("services:inbox-service")