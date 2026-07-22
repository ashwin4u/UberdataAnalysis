import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class UberReducer extends Reducer<Text, Text, Text, Text>
{

    public void reduce(Text key,
                       Iterable<Text> values,
                       Context context)
            throws IOException, InterruptedException
    {

        int maxTrips = Integer.MIN_VALUE;

        String maxDate = "";

        for(Text value : values)
        {

            String[] fields = value.toString().split(",");

            String date = fields[0];

            int trips = Integer.parseInt(fields[1]);

            if(trips > maxTrips)
            {

                maxTrips = trips;

                maxDate = date;

            }

        }

        context.write(key,
                new Text(maxDate + "\t" + maxTrips));

    }

}