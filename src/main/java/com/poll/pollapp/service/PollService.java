package com.poll.pollapp.service;

import com.poll.pollapp.model.OptionVote;
import com.poll.pollapp.model.Poll;
import com.poll.pollapp.repository.PollRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PollService {
    private final PollRepository pollRepository;

    public PollService(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(Long id) {
        return pollRepository.findById(id);
    }

    public void vote(Long pollId, int optionIndex) {
        //Get poll by Id from DB
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll not found"));

        //Get all its options
        List<OptionVote> options = poll.getOptions();

        //If index not valid, throw error
        if(optionIndex<0 || optionIndex>=options.size()){
            throw new IllegalArgumentException("Invalid option index");
        }

        //Get selected option by index
        OptionVote selectedOption = options.get(optionIndex);

        //Increment vote count for selected option
        selectedOption.setVoteCount(selectedOption.getVoteCount()+1);

        //Save the incremented count into DB
        pollRepository.save(poll);
    }
}
