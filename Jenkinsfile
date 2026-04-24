pipeline {
    agent any

    tools {
        maven 'Maven'  // Assuming Maven is configured in Jenkins Global Tool Configuration
        jdk 'JDK11'    // Assuming JDK is configured
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Start Selenium Grid') {
            steps {
                dir('grid') {
                    bat 'docker-compose up -d'
                }
            }
        }

        stage('Run API Tests') {
            steps {
                bat 'mvn test -Dtest=api.tests.APITest'
            }
        }

        stage('Run UI Tests') {
            steps {
                bat 'mvn test -Dtest=ui.runners.TestRunner'
            }
        }

        stage('Run JMeter Tests') {
            steps {
                // Assuming JMeter is installed and in PATH
                bat 'jmeter -n -t jmeter-tests\\API_Test.jmx -l jmeter-tests\\results\\api_results.jtl'
                bat 'jmeter -n -t jmeter-tests\\HTTP_Request.jmx -l jmeter-tests\\results\\http_results.jtl'
            }
        }

        stage('Stop Selenium Grid') {
            steps {
                dir('grid') {
                    bat 'docker-compose down'
                }
            }
        }

        stage('Generate Allure Report') {
            steps {
                bat 'mvn allure:report'
            }
        }

        stage('Publish Allure Report') {
            steps {
                allure includeProperties: false, jdk: '', results: [[path: 'target/allure-results']]
            }
        }
    }

    post {
        always {
            // Clean up if needed
            dir('grid') {
                bat 'docker-compose down'  // In case of failure
            }
        }
    }
}