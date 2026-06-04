package com.eazybytes.loans.service.impl;

import com.eazybytes.loans.constants.LoansConstants;
import com.eazybytes.loans.dto.LoansDTO;
import com.eazybytes.loans.entity.Loans;
import com.eazybytes.loans.exception.LoanAlreadyExistsException;
import com.eazybytes.loans.exception.ResourceNotFoundException;
import com.eazybytes.loans.mapper.LoansMapper;
import com.eazybytes.loans.repository.LoansRepository;
import com.eazybytes.loans.service.ILoansService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class LoanServiceImpl implements ILoansService {

    private LoansRepository loansRepository;

    public void createLoan(String mobileNumber) {
        Optional<Loans> optionalLoans = loansRepository.findByMobileNumber(mobileNumber);
        if (optionalLoans.isPresent()) {

            throw new LoanAlreadyExistsException("Loan already registered with given mobileNumber "+mobileNumber);

        }
        loansRepository.save(createNewLoans(mobileNumber));


    }

    public Loans createNewLoans(String mobileNumber) {
        Loans newLoan = new Loans();
        Long randomNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNumber(Long.toString(randomNumber));
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanType(LoansConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        return newLoan;
    }

    public LoansDTO fetchLoan(String mobileNumber){
        Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Loans","mobileNumber",mobileNumber)
        );
        return LoansMapper.mapToLoansDto(loans, new LoansDTO());
    }

    public boolean updateLoan(LoansDTO loansDTO){
        Loans loans = loansRepository.findByLoanNumber(loansDTO.getLoanNumber()).orElseThrow(() ->
                new ResourceNotFoundException(
                        "Loan", "LoanNumber", loansDTO.getLoanNumber()));
        LoansMapper.mapToLoans(loansDTO, loans);
        return true;
    }

    public boolean deleteLoan(String mobileNumber){
        Loans loan = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(() ->
                new ResourceNotFoundException(
                        "Loan", "MobileNumber", mobileNumber
                ));
        loansRepository.deleteById(loan.getLoanId());
        return true;
    }


}