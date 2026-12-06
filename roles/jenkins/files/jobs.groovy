def services = [
    'natours-reviews-service',
    'natours-bookings-service',
    'natours-notification-service',
    'natours-api-gateway',
    'natours-frontend',
    'natours-tours-service',
    'natours-auth-service'
]

services.each { service ->

    pipelineJob("${service}-ci") {

        description("CI pipeline for ${service}")

        properties {
            pipelineTriggers {
                triggers {
                    githubPush()
                }
            }
        }

        definition {
            cpsScm {
                scm {
                    git {
                        remote {
                            url("https://github.com/natours-devops/${service}.git")
                        }

                        branch('*/main')
                    }
                }

                scriptPath('Jenkinsfile')
                lightweight(true)
            }
        }
    }
}
